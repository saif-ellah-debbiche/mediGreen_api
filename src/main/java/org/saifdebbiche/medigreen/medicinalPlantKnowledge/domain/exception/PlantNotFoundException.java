package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.exception;

import java.util.UUID;

public class PlantNotFoundException extends RuntimeException {
    public PlantNotFoundException(UUID id) {
        super("Plant not found with id: " + id);
    }
}
