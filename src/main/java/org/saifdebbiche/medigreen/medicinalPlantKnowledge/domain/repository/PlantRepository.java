package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository;



import org.jmolecules.architecture.hexagonal.SecondaryPort;
import org.jmolecules.ddd.annotation.Repository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.List;
import java.util.Optional;

@Repository
@SecondaryPort
public interface PlantRepository {
    Optional<Plant> findAvailablePlantByName(Plant.ScientificName scientificName);

    Optional<Plant> findByScientificName(String scientificName);
    Optional<Plant> findById(Plant.PlantId plantId);
    List<Plant> findAllById(List<Plant.PlantId> plantIds);

    List<Plant> findAll();

    Plant save(Plant plant);
    Plant update(Plant plant);



    List<Plant> fetchByPage(int rowsNumber, int pageNumber);

    void delete(Plant plant);


    boolean areConfusedPlantsExist(List<Plant.PlantId> plantsIds);


}
