package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;


import lombok.RequiredArgsConstructor;
import org.jmolecules.architecture.hexagonal.Port;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event.PlantIndexingEvent;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event.PlantTranslationEvent;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.exception.TranslationNotFoundException;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.ImageStorageService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantSearchService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlantService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.exception.PlantNotFoundException;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.PlantRepository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.ImageRecongnition.PlantPrediction;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantRecognitionService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationEntity;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationJpaRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@Port
@Service
@Transactional
@RequiredArgsConstructor
public class PlantService {

    private final PlantRepository plantRepository;
    private final PlantSearchService plantSearchService;
    private final ImageStorageService imageStorageService;
    private final PlantRecognitionService plantRecognitionService;
    private final ApplicationEventPublisher eventPublisher ;
    private final PlantTranslationService plantTranslationService;
    private final ConfusablePlantService confusablePlantService;
    public List<PlantDto> fetchPlants(){
        return plantRepository.findAll().stream().map(PlantDto::fromDomain).collect(Collectors.toList());
    }

    public PlantDto addPlant(PlantDto plantDto,MultipartFile image){
            System.out.println("Plant Dto "+plantDto);
            String imageUrl = imageStorageService.upload(image);
            Plant plant = PlantApplicationMapper.fromDto(plantDto);
            plant.setImageUrl(imageUrl);
            Plant savedPlant = plantRepository.save(plant);
            eventPublisher.publishEvent(new PlantIndexingEvent(savedPlant,plantDto.getKeywords()));
            eventPublisher.publishEvent(new PlantTranslationEvent(savedPlant));
            if(plantDto.getSimilarPlants()!=null&&!plantDto.getSimilarPlants().isEmpty()){
            List<ConfusablePlant> confusablePlants = new ArrayList<>();
            for(ConfusablePlantDto confusablePlantDto : plantDto.getSimilarPlants()){
                confusablePlants.add(new ConfusablePlant(confusablePlantDto.getConfusableWithId(),savedPlant.getPlantId().planId(),confusablePlantDto.getReason()));
            }
            confusablePlantService.saveAll(confusablePlants);
            }
        return PlantDto.fromDomain(savedPlant);
    }


    public PlantDto findPlant(UUID plantId,String lang){
        Plant plant = findPlant(new Plant.PlantId(plantId));
        PlantSearchService.PlantDetailsDto plantOtherDetails = plantSearchService.getPlantDetails(plantId);
        if(lang!=null){
        PlantTranslation translation =resolveTranslation(plant.getPlantId().planId(), lang);
        PlantDto plantDto= PlantApplicationMapper.toDTO(plant,translation);
        plantDto.setKeywords(Arrays.asList(plantOtherDetails.keywords()));
        return plantDto;
        }
        PlantDto plantDto=PlantApplicationMapper.fromDomain(plant);
        plantDto.setKeywords(Arrays.asList(plantOtherDetails.keywords()));
        return plantDto;
        }

    private PlantTranslation resolveTranslation(UUID plantId, String language) {
        return plantTranslationService.findByPlantIdAndLanguage(plantId, language)
                .or(() -> plantTranslationService.findByPlantIdAndLanguage(plantId, "en"))
                .or(() -> plantTranslationService.findAllByPlantId(plantId)
                        .stream().findFirst())
                .orElseThrow(() -> new TranslationNotFoundException(plantId, language));
    }
    private Plant findPlant(Plant.PlantId plantId){
        Plant plant = plantRepository.findById(plantId).orElse(null);
        if(plant==null) throw  new PlantNotFoundException(plantId.planId());
        return plant;
    }


    public void deletePlant(UUID plantId){
        Plant plant = findPlant(new Plant.PlantId(plantId));
        imageStorageService.delete(plant.getImageUrl());
        plantTranslationService.deleteAllByPlantId(plantId);
        confusablePlantService.removeAllWherePlantInvolved(plantId);
        plantRepository.delete(plant);
    }
    public PlantDto updatePlant(PlantDto plantDto, UUID plantId,MultipartFile image){
        Plant plant = findPlant(new Plant.PlantId(plantId));
        boolean needToTranslate=false;
        if(needToReTranslate(plantDto,plant)){
            System.out.println("plant has to retranslate");
            needToTranslate =true;
            plant.update(
                    plantDto.getName(),
                    plantDto.getScientificName(),
                    plantDto.getCommonNames(),
                    plantDto.getDescription()
            );
        }
        if(image!=null){
            plant.setImageUrl(imageStorageService.update(plant.getImageUrl(),image));
        }
        Plant updatedPlant = plantRepository.update(plant);
        eventPublisher.publishEvent(new PlantIndexingEvent(updatedPlant,plantDto.getKeywords()));
        if(needToTranslate) eventPublisher.publishEvent(new PlantTranslationEvent(updatedPlant));
            //contains the old other ids
            Set<UUID> oldSet = new HashSet<>(confusablePlantService.getConfusedWithPlants(plant.getPlantId().planId()));
            // contains the new other ids
            Set<UUID> newSet = plantDto.getSimilarPlants().stream().map(sp->sp.getConfusableWithId()).collect(Collectors.toSet());
            Set<UUID> toAdd = new HashSet<>(newSet);
            //remove all the items that exist in old and new set from new set,remains the only the onces that exist in new set and not old one(to add)
            toAdd.removeAll(oldSet);
            Set<UUID> toRemove = new HashSet<>(oldSet);
            //remove all the items that exist in old set and exist in new set from old set ,remains the items that only exist in old set -to remove)
            toRemove.removeAll(newSet);

            confusablePlantService.removeConfusions(plant.getPlantId().planId(),toRemove.stream().toList());

            if(toAdd.size()!=0){
                List<ConfusablePlant> addedConfPlants=new ArrayList<>();
                for(ConfusablePlantDto confusablePlantDto : plantDto.getSimilarPlants() ) {
                    if(toAdd.contains(confusablePlantDto.getConfusableWithId())){
                        addedConfPlants.add(new ConfusablePlant(confusablePlantDto.getConfusableWithId(),plantId,confusablePlantDto.getReason()));
                    }
                }
                confusablePlantService.saveAll(addedConfPlants);
            }
        return PlantApplicationMapper.fromDomain(updatedPlant);
    }


    private boolean needToReTranslate(PlantDto plantDto,Plant plant){
        return !(new HashSet<>(plantDto.getCommonNames()).equals(new HashSet<>(plant.getCommonNames())))||
                !plantDto.getDescription().equals(plant.getDescription()) ||
                !plantDto.getName().equals(plant.getName());
    }
    public List<String> getPlantKeywords(UUID plantId){
        return Arrays.stream(plantSearchService.getPlantKeywords(plantId)).toList();
    }

    public List<PlantPrediction> predictPlantByImage(MultipartFile image,String lang){
        List<PlantPrediction> resultPlants= new ArrayList<>();
        try{
            resultPlants = plantRecognitionService.classifyPlant(image,lang);
            resultPlants.forEach(System.out::println);
        }catch (Exception e){
            System.out.println(e.getMessage());
            System.out.println("Something went wrong classifying plant");
        }
        return resultPlants;
    }


    public List<PlantDto> fetchPlantsByPage(int numberOfPlantsByPage,int pageNumber,String lang){
        List<Plant> plants = plantRepository.fetchByPage(numberOfPlantsByPage,pageNumber);
        for(Plant plant:plants){
            System.out.println("Plant name is "+plant.getName()+" pland id is "+plant.getPlantId().planId());
        }
        System.out.println("plants number are "+plants.size());
        return getTranslatedPlants(plants,lang);

    }

    public List<PlantDto> simpleSearchForPlants(String queryText,int limit,String lang){
        List<UUID> results = plantSearchService.keywordSearch(queryText,limit);
        System.out.println("result  are "+results);
        List<Plant> plants =  plantRepository.findAllById(results.stream().map(Plant.PlantId::new).collect(Collectors.toList()));
        System.out.println("result plants are "+plants+"lang is "+lang);

        return getTranslatedPlants(plants,lang);
    }

     List<PlantDto> getTranslatedPlants(List<Plant> plants,String lang){
         List<PlantTranslation> translations = plantTranslationService.findAllByPlantIdInAndLanguage(plants.stream().map(p->p.getPlantId().planId()).collect(Collectors.toList()),lang);
         return PlantApplicationMapper.toDtos(plants,translations);

     }
    public List<PlantSearchResultDto> semanticSearchForPlants(String queryText,int limit,String lang){
        List<PlantSearchService.PlantSearchResult> plantResults = plantSearchService.semanticSearch(queryText,limit);
        for(PlantSearchService.PlantSearchResult plantSearchResult:plantResults ){
            System.out.println("result is : "+plantSearchResult.plantId());
        }
        List<PlantSearchResultDto> results = new ArrayList<>();
        List<Plant.PlantId> plantIds = plantResults.stream().map(p->new Plant.PlantId(p.plantId())).collect(Collectors.toList());
        List<Plant> plants = plantRepository.findAllById(plantIds);
        System.out.println("plants are "+plants);
        List<PlantTranslation> translations= plantTranslationService.findAllByPlantIdInAndLanguage(plantIds.stream().map(id->id.planId()).collect(Collectors.toList()),lang);
        List<PlantDto> plantDtos = PlantApplicationMapper.toDtos(plants,translations);
        for(PlantSearchService.PlantSearchResult plantSearchResult : plantResults){
            PlantDto dto = plantDtos.stream().filter(p->p.getId().equals(plantSearchResult.plantId())).findAny().orElse(null);
            if(dto!=null){
            results.add(new PlantSearchResultDto(dto,plantSearchResult.score()));
            }
            }
        return results;
    }



    public void reEmbedPlant(UUID plantId) {
        System.out.println("plant id is "+plantId);
        Plant plant =findPlant(new Plant.PlantId(plantId));
        plantSearchService.indexPlant(plant,new ArrayList<>());
    }


    public List<SimilarPlantResponse> getSimilarPlants(UUID plantId) {
        List<ConfusablePlant> confusablePlantObjects = confusablePlantService.getConfusablePlantObjects(plantId);
        List<SimilarPlantResponse> similarPlantResponses = new ArrayList<>();
        for(ConfusablePlant cp:confusablePlantObjects){
            SimilarPlantResponse similarPlantResponse = new SimilarPlantResponse();
            UUID confwithId = cp.getPlantId().equals(plantId)?cp.getOtherPlantId():cp.getPlantId();
            Plant confusedWith = findPlant(new Plant.PlantId(confwithId));
            similarPlantResponse.setConfusedWithId(confwithId);
            similarPlantResponse.setName(confusedWith.getName());
            similarPlantResponse.setReason(cp.getReason());
            similarPlantResponse.setScientificName(confusedWith.getScientificName().scientificName());
            similarPlantResponse.setImageUrl(confusedWith.getImageUrl());
            similarPlantResponses.add(similarPlantResponse);
        }
        return similarPlantResponses;
    }
}
