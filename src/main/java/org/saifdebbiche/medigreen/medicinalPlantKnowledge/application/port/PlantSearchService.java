package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.List;
import java.util.UUID;

public interface PlantSearchService {
    List<UUID> keywordSearch(String query, int limit);

    List<PlantSearchResult> semanticSearch(String query, int limit);
void indexPlant(Plant plant,List<String> keywords);
String[] getPlantKeywords(UUID plantId);
PlantDetailsDto getPlantDetails(UUID plantId);
List<PlantDetailsDto> getPlantsDetails(List<UUID> plantId);

    public record PlantSearchResult(
            UUID plantId,
            double score
    ) {}
    public record PlantDetailsDto (UUID id,
                                   String[] keywords){

    }

}
