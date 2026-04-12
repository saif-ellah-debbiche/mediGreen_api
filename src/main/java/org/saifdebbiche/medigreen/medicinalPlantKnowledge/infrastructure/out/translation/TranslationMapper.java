package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.translation;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.PlantTranslationResult;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationEntity;

import java.util.UUID;

public class TranslationMapper {

    public static PlantTranslationEntity fromResult(PlantTranslationResult plantTranslationResult, UUID plantId){
        PlantTranslationEntity plantTranslationEntity = new PlantTranslationEntity();
        plantTranslationEntity.setPlantId(plantId);
        plantTranslationEntity.setPlantName(plantTranslationResult.getPlantName());
        plantTranslationEntity.setDescription(plantTranslationResult.getDescription());
        plantTranslationEntity.setCommonNames(plantTranslationResult.getCommonNames());
        plantTranslationEntity.setLanguage(plantTranslationResult.getLanguage());
        return plantTranslationEntity;
    }
}
