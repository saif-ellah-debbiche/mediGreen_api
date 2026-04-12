package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PlantTranslation {
    private UUID translationId;
    private Plant.PlantId plantId;

    private String language;

    private String plantName;
    private String description;

    private List<String> commonNames;
    private String sourceLanguage;
    private boolean autoTranslated;
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
