package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter
@Setter
@ToString
public class ConfusablePlant {
    private Plant.PlantId confusedWithId;
    private String reason;
    private ConfusablePlant(Plant.PlantId confusedWithId,String reason){
        this.confusedWithId=confusedWithId;
        this.reason=reason;
    }

    public static ConfusablePlant toConfusablePlant(UUID confusedWithId,String reason){
        return new ConfusablePlant(new Plant.PlantId(confusedWithId),reason);
    }
}
