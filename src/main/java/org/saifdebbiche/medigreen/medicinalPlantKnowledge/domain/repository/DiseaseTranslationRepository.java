package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.DiseaseTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DiseaseTranslationRepository {
    Optional<DiseaseTranslation> findByDiseaseIdAndLanguage(UUID DiseaseId, String language);

    List<DiseaseTranslation> findAllByPlantId(UUID diseaseId);

    boolean existsByPlantIdAndLanguage(UUID DiseaseId, String language);

    void deleteAllByDiseaseId(UUID DiseaseId);

    List<DiseaseTranslation> findAllByDiseaseIdInAndLanguage(List<UUID> ids,String language);

    void save(DiseaseTranslation diseaseTranslation);
}
