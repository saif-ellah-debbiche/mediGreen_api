package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application;


import org.jmolecules.architecture.hexagonal.Port;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Port
@Service
@Transactional
public class PlantQueryService {

    private final PlantRepository plantRepository;

    private final ImageStorageService imageStorageService;


    public PlantQueryService(PlantRepository plantRepository,ImageStorageService imageStorageService){
        this.plantRepository = plantRepository;
        this.imageStorageService = imageStorageService;
    }


    public List<PlantDto> fetchPlants(){
        return plantRepository.findAll().stream().map(PlantDto::fromDomain).collect(Collectors.toList());
    }

    public PlantDto addPlant(String scientificName, List<Plant.CommonName> commonNames, String description, List<ConfusablePlant> confusablePlants, MultipartFile image){
            String imageUrl = imageStorageService.upload(image);
            if(confusablePlants!=null && !confusablePlants.isEmpty()){
                boolean areConfusedPlantsExist = plantRepository.areConfusedPlantsExist(confusablePlants.stream().map(ConfusablePlant::getConfusedWithId).collect(Collectors.toList()));
                if(!areConfusedPlantsExist){
                    throw new RuntimeException("not all confused plants exist in database,you have to choose plants that exist in database");
                }
            }

            Plant plant = new Plant(new Plant.PlantId(UUID.randomUUID()),new Plant.ScientificName(scientificName),commonNames,description,confusablePlants,imageUrl);
                System.out.println("Plkant is : "+plant);
            Plant savedPlant = plantRepository.save(plant);
            System.out.println("saved plant : "+savedPlant);
            return PlantDto.fromDomain(savedPlant);
    }


    public List<PlantDto> fetchPlantsByPage(int numberOfPlantsByPage,int pageNumber){
        return plantRepository.fetchByPage(numberOfPlantsByPage,pageNumber).stream().map(PlantDto::fromDomain).collect(Collectors.toList());
    }

    public List<PlantDto> simpleSearchForPlants(String queryText,int limit){
        return plantRepository.findByExactMatch(queryText,limit).stream().map(PlantDto::fromDomain).collect(Collectors.toList());
    }

    public List<PlantDto> semanticSearchForPlants(String queryText,int limit){
        return plantRepository.findBySemanticQuery(queryText,limit).stream().map(PlantDto::fromDomain).collect(Collectors.toList());
    }




}
