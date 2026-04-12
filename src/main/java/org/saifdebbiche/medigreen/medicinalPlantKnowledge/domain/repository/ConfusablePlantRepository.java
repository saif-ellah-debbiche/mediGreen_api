package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;

import java.util.List;
import java.util.UUID;

public interface ConfusablePlantRepository {
    void save(ConfusablePlant confusablePlant);
    void delete(ConfusablePlant confusablePlant);

    List<UUID> findByPlant(UUID plantId);

    void saveAll(List<ConfusablePlant> confusablePlants);

    void deleteAll(List<ConfusablePlant> confusablePlants);

    void deleteByPlant(UUID plantId);

    List<ConfusablePlant> findConfusableObjectsOfPlant(UUID plantId);
}
