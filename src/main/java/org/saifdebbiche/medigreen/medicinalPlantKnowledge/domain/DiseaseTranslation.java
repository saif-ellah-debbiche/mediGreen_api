package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@Data
@Builder
public class DiseaseTranslation {
    private UUID translationId;
    private Disease.DiseaseId diseaseId;

    private String language;

    private String sourceLanguage;
    private boolean autoTranslated;
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    private Disease.DiseaseName diseaseName;

    private String description;
    private List<String>  symptoms;
    private List<String> complications;
    private List<String> preventions;
    private List<Remedy.RemedyId> remedies;
}
