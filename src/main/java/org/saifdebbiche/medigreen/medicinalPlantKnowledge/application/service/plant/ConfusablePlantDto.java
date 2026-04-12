package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusionReason;

import java.util.UUID;

@AllArgsConstructor
@Data
public class ConfusablePlantDto {
    private UUID confusableWithId;
    private ConfusionReason reason;
}
