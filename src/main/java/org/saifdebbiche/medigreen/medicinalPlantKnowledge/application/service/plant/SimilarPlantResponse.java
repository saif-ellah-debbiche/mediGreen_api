package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import lombok.Data;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusionReason;

import java.util.UUID;

@Data
public class SimilarPlantResponse {
    private String name;
    private String scientificName;
    private ConfusionReason reason;
    private UUID confusedWithId;
    private String imageUrl;
}
