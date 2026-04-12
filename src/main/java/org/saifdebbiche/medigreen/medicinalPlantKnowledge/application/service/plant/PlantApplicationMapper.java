package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationEntity;

import java.util.*;

public class PlantApplicationMapper {
    public static Plant fromDto(PlantDto plantDto){
        return new Plant(
                new Plant.PlantId(plantDto.getId()),
                plantDto.getName(),
                new Plant.ScientificName(plantDto.getScientificName()),
                new ArrayList<>(plantDto.getCommonNames()),
                plantDto.getDescription(),
                plantDto.getImageUrl());
    }


    public static PlantDto fromDomain(Plant plant){
        return PlantDto.fromDomain(plant);
    }



    public static PlantDto toDTO(Plant plant, PlantTranslation t) {
        return PlantDto.builder()
                .id(plant.getPlantId().planId())
                .scientificName(plant.getScientificName().scientificName())
                .language(t.getLanguage())
                .name(t.getPlantName())
                .description(t.getDescription())
                .commonNames(t.getCommonNames())
//                .targetDiseases(t.getTargetDiseases())
//                .preparation(t.getPreparation())
//                .sideEffects(t.getSideEffects())
                .imageUrl(plant.getImageUrl())
                .build();
    }

    public static PlantDto fromTranslatedPlant(PlantTranslationResult plantTranslationResult, Plant plant) {
        return PlantDto.builder()
                .name(plantTranslationResult.getPlantName())
                .description(plantTranslationResult.getDescription())
                .scientificName(plantTranslationResult.getScientificName())
                .commonNames(plantTranslationResult.getCommonNames())
                .imageUrl(plant.getImageUrl())
                .build();

    }

    public static List<PlantDto> toDtos(List<Plant> plants, List<PlantTranslation> translations) {
        List<PlantDto> plantDtos=new ArrayList<>();
        Map<UUID,PlantTranslation> plantTranslationEntityMap = new HashMap<>();
        Map<UUID,Plant> plantMap = new HashMap<>();
        for(PlantTranslation translation : translations){
            plantTranslationEntityMap.put(translation.getPlantId().planId(),translation);

        }
        for(Plant plant: plants){
            plantMap.put(plant.getPlantId().planId(),plant);

        }
        for(UUID plantId:plantMap.keySet()){
            if(plantTranslationEntityMap.get(plantId)==null){
                plantDtos.add(toDto(plantMap.get(plantId)));
            }else{
            plantDtos.add(toDTO(plantMap.get(plantId),plantTranslationEntityMap.get(plantId)));
            }
        }
        return plantDtos;

    }

    public static PlantDto toDto(Plant plant){
        return PlantDto.builder()
                .id(plant.getPlantId().planId())
                .scientificName(plant.getScientificName().scientificName())
                .name(plant.getName())
                .description(plant.getDescription())
                .commonNames(plant.getCommonNames().stream().toList())
//                .targetDiseases(t.getTargetDiseases())
//                .preparation(t.getPreparation())
//                .sideEffects(t.getSideEffects())
                .imageUrl(plant.getImageUrl())
                .build();
    }
}
