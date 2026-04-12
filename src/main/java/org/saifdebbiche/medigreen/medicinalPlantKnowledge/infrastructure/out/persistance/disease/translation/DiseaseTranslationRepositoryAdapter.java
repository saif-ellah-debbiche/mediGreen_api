package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.disease.translation;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.DiseaseTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.DiseaseTranslationRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class DiseaseTranslationRepositoryAdapter implements DiseaseTranslationRepository {
    @Override
    public Optional<DiseaseTranslation> findByDiseaseIdAndLanguage(UUID DiseaseId, String language) {
        return Optional.empty();
    }

    @Override
    public List<DiseaseTranslation> findAllByPlantId(UUID diseaseId) {
        return null;
    }

    @Override
    public boolean existsByPlantIdAndLanguage(UUID DiseaseId, String language) {
        return false;
    }

    @Override
    public void deleteAllByDiseaseId(UUID DiseaseId) {

    }

    @Override
    public List<DiseaseTranslation> findAllByDiseaseIdInAndLanguage(List<UUID> ids, String language) {
        return null;
    }

    @Override
    public void save(DiseaseTranslation diseaseTranslation) {

    }
}
