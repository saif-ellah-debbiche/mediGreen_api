package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;
import org.springframework.stereotype.Component;

@Component
public class PlantTranslationInfraMapper {
    public PlantTranslationEntity fromDomain(PlantTranslation plantTranslation){
        return PlantTranslationEntity.builder()
                .plantId(plantTranslation.getPlantId().planId())
                .language(plantTranslation.getLanguage())
                .autoTranslated(plantTranslation.isAutoTranslated())
                .plantName(plantTranslation.getPlantName())
                .description(plantTranslation.getDescription())
                .updatedAt(plantTranslation.getUpdatedAt())
                .createdAt(plantTranslation.getCreatedAt())
                .sourceLanguage(plantTranslation.getSourceLanguage())
                .commonNames(String.join(",", plantTranslation.getCommonNames()))
                .build();
    }
}
