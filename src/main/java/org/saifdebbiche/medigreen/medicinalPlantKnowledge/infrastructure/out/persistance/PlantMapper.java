package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.Collections;
import java.util.Optional;
import java.util.stream.Collectors;

public class PlantMapper {
    public static Plant toDomain(PlantEntity entity) {

        return Plant.toPlant(new Plant.PlantId(entity.getId()),
                new Plant.ScientificName(entity.getScientificName().scientificName()),

                Optional.ofNullable(entity.getCommonNames())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(c -> new Plant.CommonName(c.getName(), c.getRegion()))
                        .toList(),

                entity.getDescription(),

                Optional.ofNullable(entity.getConfusions())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(c -> ConfusablePlant.toConfusablePlant(
                                c.getConfusedWith().getId(),
                                c.getReason()))
                        .toList(),

                entity.getImageUrl()
        );
    }

    public static PlantEntity toEntity(Plant plant, Float[] embedding) {
        PlantEntity plantEntity = new PlantEntity();
        plantEntity.setScientificName(plant.getScientificName());
        plantEntity.setCommonNames( plant.getCommonNames().stream().map(PlantMapper::toCommonNameEntity).collect(Collectors.toList()));
        plantEntity.setDescription(plant.getDescription());
        plantEntity.setImageUrl(plant.getImageUrl());
        plantEntity.setEmbedding(embedding);
        return plantEntity;
    }

    public static CommonNameEmbeddable toCommonNameEntity(Plant.CommonName commonName){
        CommonNameEmbeddable commonNameEmbeddable = new CommonNameEmbeddable();
        commonNameEmbeddable.setName(commonName.name());
        commonNameEmbeddable.setRegion(commonName.region());
        return commonNameEmbeddable;
    }

}
