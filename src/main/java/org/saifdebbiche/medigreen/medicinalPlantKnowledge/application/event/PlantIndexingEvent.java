package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event;

import lombok.Getter;
import lombok.ToString;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.List;
import java.util.UUID;

@Getter
@ToString
public class PlantIndexingEvent {
    Plant plant;
    List<String> keywords;

    public PlantIndexingEvent(){


    }
    public PlantIndexingEvent(Plant plant,List<String> keywords){
        this.keywords=keywords;
        this.plant = plant;

    }

}
