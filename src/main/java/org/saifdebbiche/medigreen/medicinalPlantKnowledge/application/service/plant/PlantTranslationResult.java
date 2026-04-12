package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlantTranslationResult {
    private String language;
    private String plantName;
    private String scientificName;
    private String description;
    private List<String> commonNames;
    private List<String> targetDiseases;
    private String preparation;
    private String sideEffects;
}