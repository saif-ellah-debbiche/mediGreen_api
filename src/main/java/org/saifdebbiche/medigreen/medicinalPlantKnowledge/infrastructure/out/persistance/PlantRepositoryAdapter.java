package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance;


import lombok.RequiredArgsConstructor;
import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantRepository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.embeding.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@SecondaryAdapter
@Component
@Transactional
@RequiredArgsConstructor
public class PlantRepositoryAdapter implements PlantRepository {
    private final PlantJpaRepository plants;
    private final EmbeddingService embeddingService;


    @Override
    public Optional<Plant> findAvailablePlantByName(Plant.ScientificName scientificName) {
        return Optional.empty();
    }

    @Override
    public Optional<Plant> findByScientificName(String scientificName) {
        return plants.findByScientificName(scientificName).map(PlantMapper::toDomain);
    }

    @Override
    public List<Plant> findAll() {
        return plants.findAll().stream().map(PlantMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Plant save(Plant plant) {
        String textToEmbed = buildEmbeddingText(plant);
        Float[] embedding = embeddingService.getEmbedding(textToEmbed);
        PlantEntity plantEntity = PlantMapper.toEntity(plant,embedding);
        if(plant.getConfusablePlants()!=null&&!plant.getConfusablePlants().isEmpty()){
            plantEntity.setConfusions(new ArrayList<>());
            List<PlantEntity> plantsConfusedWith = plants.findAllById(plant.getConfusablePlants().stream().map(confusablePlant -> confusablePlant.getConfusedWithId().planId()).collect(Collectors.toList()));
            plantsConfusedWith.stream().forEach(plantC -> plantEntity.getConfusions().add(new ConfusablePlantEntity()));
         }
        return PlantMapper.toDomain(plants.save(plantEntity));
    }

    public String buildEmbeddingText(Plant plant) {
        return """
            Plant information.
            Scientific name: %s.
            Common names: %s.
            Description: %s.
            """
                .formatted(
                        plant.getScientificName(),
                        plant.getCommonNames().stream().map(Plant.CommonName::name).collect(Collectors.toSet()),
                        plant.getDescription()
                );
    }

    @Override
    public List<Plant> fetchByPage(int rowsNumber, int offset) {
        Pageable pageable = PageRequest.of(offset, rowsNumber);
        return plants.findAll(pageable).stream().map(PlantMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Plant> findByExactMatch(String queryText,int limit) {
        Pageable resultsCount = PageRequest.of(0, limit);
        return plants.searchPlantContains(queryText,resultsCount).stream().map(PlantMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Plant> findBySemanticQuery(String queryText,int limit) {
        Float[] embedding = embeddingService.getEmbedding("query: "+queryText);
        return plants.searchSimilar(embedding,limit);
    }

    @Override
    public boolean areConfusedPlantsExist(List<Plant.PlantId> plantsIds) {
        long existingPlants = plants.countExistingByIds(plantsIds.stream().map(Plant.PlantId::planId).collect(Collectors.toList()));
        if(!(existingPlants !=plantsIds.size())) return false;
        return true;
    }

}
