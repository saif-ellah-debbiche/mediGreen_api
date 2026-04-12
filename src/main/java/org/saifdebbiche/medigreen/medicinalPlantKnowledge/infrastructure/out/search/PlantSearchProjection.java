package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search;

import java.util.UUID;

public interface PlantSearchProjection {
    UUID getPlantId();
    double getScore();
}
