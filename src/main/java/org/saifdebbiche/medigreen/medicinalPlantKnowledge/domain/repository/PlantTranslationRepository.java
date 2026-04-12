package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlantTranslationRepository {
    Optional<PlantTranslation> findByPlantIdAndLanguage(UUID plantId, String language);

    List<PlantTranslation> findAllByPlantId(UUID plantId);

    boolean existsByPlantIdAndLanguage(UUID plantId, String language);

    void deleteAllByPlantId(UUID plantId);

    List<PlantTranslation> findAllByPlantIdInAndLanguage(List<UUID> ids,String language);
    void save(PlantTranslation plantTranslation);
}
