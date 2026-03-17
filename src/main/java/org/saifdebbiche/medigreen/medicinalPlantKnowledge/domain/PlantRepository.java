package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;



import org.jmolecules.architecture.hexagonal.SecondaryPort;
import org.jmolecules.ddd.annotation.Repository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.PlantEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@SecondaryPort
public interface PlantRepository {
    Optional<Plant> findAvailablePlantByName(Plant.ScientificName scientificName);

    Optional<Plant> findByScientificName(String scientificName);


    List<Plant> findAll();

    Plant save(Plant plant);


    List<Plant> fetchByPage(int rowsNumber, int pageNumber);

    List<Plant> findByExactMatch(String queryText,int limit);

    List<Plant> findBySemanticQuery(String queryText,int limit);

    boolean areConfusedPlantsExist(List<Plant.PlantId> plantsIds);

}
