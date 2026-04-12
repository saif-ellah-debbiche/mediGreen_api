package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Data
public class PlantTranslationEvent {
    private Plant plant;
}
