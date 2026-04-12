package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.PlantTranslationResult;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusionReason;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationEntity;

import java.util.ArrayList;
import java.util.List;

public class PlantInfraMapper {
    public static Plant toDomain(PlantEntity entity) {

         return Plant.toPlant(new Plant.PlantId(entity.getId()),
                entity.getPlantName(),
                new Plant.ScientificName(entity.getScientificName().scientificName()),
                entity.getCommonNames(),
                entity.getDescription(),
                 entity.getImageUrl()
        );
    }

    public static Plant toDomain(PlantEntity entity, PlantTranslationResult translationResult) {

        return Plant.toPlant(new Plant.PlantId(entity.getId()),
                translationResult.getPlantName(),
                new Plant.ScientificName(entity.getScientificName().scientificName()),
                translationResult.getCommonNames(),
                translationResult.getDescription(),
                entity.getImageUrl()
        );
    }

    public static PlantEntity toEntity(Plant plant) {
        PlantEntity plantEntity = new PlantEntity();
        plantEntity.setScientificName(plant.getScientificName());
        plantEntity.setImageUrl(plant.getImageUrl());
        plantEntity.setDescription(plant.getDescription());
        plantEntity.setCommonNames(plant.getCommonNames().stream().toList());
        plantEntity.setPlantName(plant.getName());
        return plantEntity;
    }

    public static CommonNameEmbeddable toCommonNameEntity(String commonName){
        CommonNameEmbeddable commonNameEmbeddable = new CommonNameEmbeddable();
        commonNameEmbeddable.setName(commonName);
        return commonNameEmbeddable;
    }

    public static ConfusablePlant toDomain(ConfusablePlantEntity entity) {
        return new ConfusablePlant(
                entity.getPlantId(),
                entity.getConfusedWithPlantId(),
                ConfusionReason.valueOf(entity.getReason())
        );
    }

    public static ConfusablePlantEntity toEntity(ConfusablePlant domain) {
        ConfusablePlantEntity e = new ConfusablePlantEntity();
        e.setPlantId(domain.getPlantId());
        e.setConfusedWithPlantId(domain.getOtherPlantId());
        e.setReason(domain.getReason().name());
        return e;
    }


    public static PlantTranslation translationToDomain(PlantTranslationEntity plantTranslationEntity){
        PlantTranslation plantTranslation= new PlantTranslation();
        plantTranslation.setTranslationId(plantTranslationEntity.getId());
        plantTranslation.setPlantId(new Plant.PlantId( plantTranslationEntity.getPlantId()));
        plantTranslation.setDescription(plantTranslationEntity.getDescription());
        plantTranslation.setLanguage(plantTranslationEntity.getLanguage());
        plantTranslation.setCommonNames(plantTranslationEntity.getCommonNames());
        plantTranslation.setPlantName(plantTranslationEntity.getPlantName());
        plantTranslation.setSourceLanguage(plantTranslationEntity.getSourceLanguage());
        plantTranslation.setAutoTranslated(plantTranslationEntity.isAutoTranslated());
        return plantTranslation;
    }
    public static PlantTranslationEntity translationFromDomain(PlantTranslation plantTranslation){
        PlantTranslationEntity plantTranslationEntity= new PlantTranslationEntity();
        plantTranslationEntity.setId(plantTranslation.getTranslationId());
        plantTranslationEntity.setPlantId(plantTranslation.getPlantId().planId());
        plantTranslationEntity.setPlantName(plantTranslation.getPlantName());
        plantTranslationEntity.setDescription(plantTranslation.getDescription());
        plantTranslationEntity.setLanguage(plantTranslation.getLanguage());
        plantTranslationEntity.setCommonNames(plantTranslation.getCommonNames());
        plantTranslationEntity.setSourceLanguage(plantTranslation.getSourceLanguage());
        plantTranslationEntity.setAutoTranslated(plantTranslation.isAutoTranslated());
        return plantTranslationEntity;
    }
    public static List<PlantTranslation> translationsToDomain(List<PlantTranslationEntity> translationEntities){
        List<PlantTranslation> plantTranslations = new ArrayList<>();
        for(PlantTranslationEntity plantTranslationEntity: translationEntities){
            plantTranslations.add(translationToDomain(plantTranslationEntity));
        }
        return plantTranslations;
    }

    public static List<PlantTranslationEntity> translationsFromDomain(List<PlantTranslation> translations){
        List<PlantTranslationEntity> plantTranslationEntities = new ArrayList<>();
        for(PlantTranslation plantTranslations: translations){
            plantTranslationEntities.add(translationFromDomain(plantTranslations));
        }
        return plantTranslationEntities;
    }


}
