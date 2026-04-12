package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search;

import lombok.RequiredArgsConstructor;
import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantSearchService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.PlantSearchRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SecondaryAdapter
@Component
@Transactional
@RequiredArgsConstructor
public class PlantSearchRepositoryAdapter implements PlantSearchRepository {
    private final PlantSearchJpaAdapter jpaAdapter;

    @Override
    public void saveEmbedding(UUID plantId, float[] embedding,String searchableTsv) {
        PlantEmbedding plantEmbedding = new PlantEmbedding();
        plantEmbedding.setEmbedding(embedding);
        plantEmbedding.setPlantId(plantId);
        plantEmbedding.setSearchableTsv(searchableTsv);
        jpaAdapter.save(plantEmbedding);
    }

    @Override
    public void saveEmbedding(UUID plantId, float[] embedding) {
        PlantEmbedding plantEmbedding = new PlantEmbedding();
        plantEmbedding.setEmbedding(embedding);
        plantEmbedding.setPlantId(plantId);
        jpaAdapter.save(plantEmbedding);
    }

    @Override
    public void updateEmbedding(UUID plantId, float[] embedding) {
        PlantEmbedding plantEmbedding = jpaAdapter.findById(plantId).orElse(null);
        if(plantEmbedding==null) throw new RuntimeException("embedding was not found");
        plantEmbedding.setEmbedding(embedding);
        plantEmbedding.setPlantId(plantId);
        jpaAdapter.save(plantEmbedding);
    }

    @Override
    public List<UUID> normalSearch(String query, int limit) {
        return jpaAdapter.normalSearch(query.toLowerCase(),limit);
    }

    @Override
    public List<PlantSearchService.PlantSearchResult> advancedAISearch(float[] embedding, int limit) {
            String vecStr = Arrays.toString(embedding).replace(" ", "");
            double threshold = 0.2;
            List<Object[]> logs = jpaAdapter.logSimilarities(vecStr, threshold, limit);
            logs.forEach(row -> System.out.println("Plant: " + row[0] + " | Distance: " + row[1]));
            return jpaAdapter.advancedAISearchRaw(vecStr,threshold,limit).stream()
                    .map(p -> new PlantSearchService.PlantSearchResult(
                            p.getPlantId(),
                            p.getScore()
                    ))
                    .toList();

    }

    @Override
    public Optional<PlantEmbedding> getEmbeddingById(UUID embeddingID) {
        return jpaAdapter.findById(embeddingID);
    }

    @Override
    public Optional<PlantEmbedding> getEmbeddingByPlantId(UUID plantId) {
        return jpaAdapter.findByPlantId(plantId);
    }

    @Override
    public PlantEmbedding save(PlantEmbedding plantEmbedding) {
        return jpaAdapter.save(plantEmbedding);

    }

    @Override
    public String getKeywords(UUID plantId) {
        return jpaAdapter.getKeywords(plantId);
    }
}
