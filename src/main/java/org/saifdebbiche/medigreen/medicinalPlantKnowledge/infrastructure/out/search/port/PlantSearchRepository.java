package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port;


import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantSearchService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.PlantEmbedding;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlantSearchRepository {
    void saveEmbedding(UUID plantId, float[] embedding,String searchableTsv);
    void saveEmbedding(UUID plantId, float[] embedding);
    void updateEmbedding(UUID plantId, float[] embedding);
    List<UUID> normalSearch(String query, int limit);
    List<PlantSearchService.PlantSearchResult> advancedAISearch(float[] embeding, int limit);
    Optional<PlantEmbedding> getEmbeddingById(UUID embeddingID);
    PlantEmbedding save(PlantEmbedding plantEmbedding);
    String getKeywords(UUID plantId);
    Optional<PlantEmbedding> getEmbeddingByPlantId(UUID plantId) ;

    }
