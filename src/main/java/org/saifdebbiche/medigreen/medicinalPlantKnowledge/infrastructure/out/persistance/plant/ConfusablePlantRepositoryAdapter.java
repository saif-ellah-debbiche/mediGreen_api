package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.ConfusablePlantRepository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.ConfusablePlantEntity;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.ConfusablePlantJpa;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.ConfusablePlantMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;


@Component
@RequiredArgsConstructor
public class ConfusablePlantRepositoryAdapter implements ConfusablePlantRepository {
    private final ConfusablePlantJpa confusablePlantJpa;
    private final ConfusablePlantMapper confusablePlantMapper;
    @Override
    public void save(ConfusablePlant confusablePlant) {
        confusablePlantJpa.save(confusablePlantMapper.toEntity(confusablePlant));
    }

    @Override
    public void delete(ConfusablePlant confusablePlant) {
        confusablePlantJpa.delete(confusablePlantMapper.toEntity(confusablePlant));
    }

    @Override
    public List<UUID> findByPlant(UUID plantId) {
        return confusablePlantJpa.findIdsAllByPlantInvolved(plantId);
    }

    @Override
    public void saveAll(List<ConfusablePlant> confusablePlants) {
            List<ConfusablePlantEntity> confusablePlantEntities =confusablePlants.stream().map(confusablePlantMapper::toEntity).toList();
            confusablePlantJpa.saveAll(confusablePlantEntities);
    }

    @Override
    public void deleteAll(List<ConfusablePlant> confusablePlants) {
        List<UUID> plantIds = confusablePlants.stream().map(cp->cp.getPlantId()).toList();
        List<UUID> otherPlantsIds = confusablePlants.stream().map(cp->cp.getOtherPlantId()).toList();
        confusablePlantJpa.deleteAllByPlantIdInAndConfusedWithPlantIdIn(plantIds,otherPlantsIds);
    }

    @Override
    public void deleteByPlant(UUID plantId) {
        confusablePlantJpa.deleteAllByPlantId(plantId);
    }

    @Override
    public List<ConfusablePlant> findConfusableObjectsOfPlant(UUID plantId) {
        return confusablePlantJpa.findAllByPlantInvolved(plantId).stream().map(confusablePlantMapper::toDomain).toList();
    }


}
