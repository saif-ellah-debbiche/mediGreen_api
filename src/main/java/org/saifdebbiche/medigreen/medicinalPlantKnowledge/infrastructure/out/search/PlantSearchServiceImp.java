package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantSearchService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.EmbedRequest;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.EmbedResponse;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.EmbeddingService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.PlantSearchRepository;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
@RequiredArgsConstructor
public class PlantSearchServiceImp implements PlantSearchService {
    private final PlantSearchRepository plantSearchRepository;
    private final EmbeddingService embeddingService;
    @Override
    public List<UUID> keywordSearch(String query, int limit) {
        return plantSearchRepository.normalSearch(query,limit);
    }

    @Override
public List<PlantSearchResult> semanticSearch(String query, int limit) {
        float[] embedding=embeddingService.embed(buildEmbeddingRequestForQuery(query)).getEmbedding();
        return plantSearchRepository.advancedAISearch(embedding,limit);
    }

    @Override
    public void indexPlant(Plant plant, List<String> keywords) {
        if(plant == null) throw new RuntimeException("plant was not found to index it");
        System.out.println("Plant is "+plant);
        PlantEmbedding plantEmbedding = plantSearchRepository.getEmbeddingByPlantId(plant.getPlantId().planId()).orElse(null);
        System.out.println("embedding is "+plantEmbedding);
        if(plantEmbedding ==null){
            System.out.println("the embeding is null so we are stting it is plant id to "+plant.getPlantId().planId());
            plantEmbedding = new PlantEmbedding();
            plantEmbedding.setPlantId(plant.getPlantId().planId());
        }
        System.out.println("embeding now is "+plantEmbedding);

        EmbedResponse embedResponse = embeddingService.embed(buildEmbeddingRequestForPlant(plant,keywords));
        Set<String> allKeywords = new HashSet<>();
        allKeywords.addAll(embedResponse.getUsedKeywords());
        allKeywords.addAll(keywords);
        plantEmbedding.setKeywords(allKeywords);
        plantEmbedding.setEmbedding(embedResponse.getEmbedding());
        plantEmbedding.setSearchableText(buildSearchableTsv(plant,allKeywords));



        PlantEmbedding savedEmbeding= plantSearchRepository.save(plantEmbedding);
        System.out.println("new plant embedding : " +savedEmbeding);
        System.out.println("plant entity "+plant);
    }



    @Override
    public String[] getPlantKeywords(UUID plantId) {
        String keywords = plantSearchRepository.getKeywords(plantId);
        if (keywords != null && !keywords.isBlank()) {
            return keywords.split(",");
        }
        return new String[0]; // empty array
    }

    @Override
    public PlantDetailsDto getPlantDetails(UUID plantId) {
        return null;
    }

    @Override
    public List<PlantDetailsDto> getPlantsDetails(List<UUID> plantId) {
        return null;
    }

    public String buildSearchableTsv(Plant plant,Set<String> keywords) {
        return "name: %s. Scientific name: %s. Common names: %s. Description: %s. Keywords: %s"
                .formatted(
                        plant.getName(),
                        plant.getScientificName().scientificName(),
                        String.join(",",plant.getCommonNames()),
                        plant.getDescription(),
                        String.join(", ", keywords)
                );
    }
    public EmbedRequest buildEmbeddingRequestForPlant(Plant plant,List<String> keywords) {
        EmbedRequest request = new EmbedRequest();
        request.setType("plant");
        request.setName(plant.getName());
        request.setScientific_name(plant.getScientificName().scientificName());
        request.setCommon_names(plant.getCommonNames().stream().toList());
        if(keywords!=null&&!keywords.isEmpty()){
            request.setKeywords(keywords);
        }
//
//        request.setTarget_diseases(
//                plant.getTargetDiseases() != null
//                        ? plant.getTargetDiseases()
//                        : List.of()
//        );

        request.setDescription(plant.getDescription());
        return request;
    }
    public EmbedRequest buildEmbeddingRequestForQuery(String query) {
        EmbedRequest request = new EmbedRequest();
        request.setType("query");
        request.setText(query);
        return request;
    }

}
