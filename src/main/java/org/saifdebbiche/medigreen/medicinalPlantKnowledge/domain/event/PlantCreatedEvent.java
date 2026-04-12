package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.event;

import lombok.Getter;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

public class PlantCreatedEvent {
    private final Plant.PlantId plantId;

    public PlantCreatedEvent( Plant.PlantId plantId) {
        this.plantId = plantId;
    }


    public Plant.PlantId getPlantId() {
        return plantId;
    }
}
