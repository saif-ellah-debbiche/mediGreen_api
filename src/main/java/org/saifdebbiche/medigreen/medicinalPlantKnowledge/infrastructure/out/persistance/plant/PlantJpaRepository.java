package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.PlantEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlantJpaRepository extends JpaRepository<PlantEntity, UUID> {
    Optional<PlantEntity> findByScientificName(String scientificName);


    Page<PlantEntity> findAll(Pageable pageable);
    @Query("""
        SELECT COUNT(p)
        FROM PlantEntity p
        WHERE p.id IN :ids
    """)
    long countExistingByIds(List<UUID> ids);

    @Query("""
        SELECT p
        FROM PlantEntity p
        WHERE p.id IN :ids
    """)
    List<PlantEntity> findAllByIds(List<UUID> ids);
}
