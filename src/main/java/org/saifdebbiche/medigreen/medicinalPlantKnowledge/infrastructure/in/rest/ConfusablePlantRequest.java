package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.in.rest;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.UUID;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class ConfusablePlantRequest {
    private UUID confusedWithId;
    private String reason;
    public ConfusablePlant toDomain(){
        return ConfusablePlant.toConfusablePlant(confusedWithId,reason);
    }
}
