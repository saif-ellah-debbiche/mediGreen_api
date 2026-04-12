package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.PlantTranslationRepository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.PlantInfraMapper;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.translation.TranslationMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@RequiredArgsConstructor
@Component
public class PlantTranslationRepositoryAdapter implements PlantTranslationRepository {
    private final PlantTranslationJpaRepository jpa;
    private final PlantTranslationInfraMapper mapper;

    @Override
    public Optional<PlantTranslation> findByPlantIdAndLanguage(UUID plantId, String language) {
        PlantTranslationEntity plantTranslationEntity=jpa.findByPlantIdAndLanguage(plantId,language).orElse(null);
       if(plantTranslationEntity==null) return Optional.empty();
        return Optional.of(PlantInfraMapper.translationToDomain(plantTranslationEntity));
    }

    @Override
    public List<PlantTranslation> findAllByPlantId(UUID plantId) {
        List<PlantTranslationEntity> plantTranslationEntities=jpa.findAllByPlantId(plantId);
        return PlantInfraMapper.translationsToDomain(plantTranslationEntities);
    }

    @Override
    public boolean existsByPlantIdAndLanguage(UUID plantId, String language) {
        return jpa.existsByPlantIdAndLanguage(plantId,language);
    }

    @Override
    public void deleteAllByPlantId(UUID plantId) {
            jpa.deleteAllByPlantId(plantId);
    }

    @Override
    public List<PlantTranslation> findAllByPlantIdInAndLanguage(List<UUID> ids, String language) {
        List<PlantTranslationEntity> plantTranslationEntities = jpa.findAllByPlantIdInAndLanguage(ids,language);
        System.out.println("translation entities "+plantTranslationEntities.size());
        return PlantInfraMapper.translationsToDomain(plantTranslationEntities);
    }

    @Override
    public void save(PlantTranslation plantTranslation) {
        jpa.save( mapper.fromDomain(plantTranslation));
    }
}
