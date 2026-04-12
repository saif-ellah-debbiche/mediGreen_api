package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation;


import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlantTranslationJpaRepository extends JpaRepository<PlantTranslationEntity,UUID> {
    Optional<PlantTranslationEntity> findByPlantIdAndLanguage(UUID plantId, String language);

    List<PlantTranslationEntity> findAllByPlantId(UUID plantId);

    boolean existsByPlantIdAndLanguage(UUID plantId, String language);

    void deleteAllByPlantId(UUID plantId);

    List<PlantTranslationEntity> findAllByPlantIdInAndLanguage(List<UUID> ids,String language);}
