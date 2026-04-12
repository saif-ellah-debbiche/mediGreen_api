package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.ConfusablePlantRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConfusablePlantService {
    private final ConfusablePlantRepository repository;

    public void markAsConfusable(UUID p1, UUID p2, ConfusionReason reason) {
        ConfusablePlant cp = new ConfusablePlant(p1, p2, reason);
        repository.save(cp);
    }

    public void removeConfusion(UUID p1, UUID p2) {
        ConfusablePlant cp = new ConfusablePlant(p1, p2, null);
        repository.delete(cp);
    }

    public void removeConfusions(UUID plantId, List<UUID> otherPlants) {
        List<ConfusablePlant> confusablePlants =new ArrayList<>();
        for(UUID otherPlant : otherPlants){
        ConfusablePlant cp = new ConfusablePlant(plantId, otherPlant, null);
            confusablePlants.add(cp);
        }
        repository.deleteAll(confusablePlants);
    }

    public void saveAll(List<ConfusablePlant> confusablePlants) {
        repository.saveAll(confusablePlants);
    }

    public List<UUID> getConfusedWithPlants(UUID plantId) {
        return repository.findByPlant(plantId);
    }

    public List<ConfusablePlant> getConfusablePlantObjects(UUID plantId) {
        return repository.findConfusableObjectsOfPlant(plantId);
    }

    public void removeAllWherePlantInvolved(UUID plantId) {
        repository.deleteByPlant(plantId);
    }
}
