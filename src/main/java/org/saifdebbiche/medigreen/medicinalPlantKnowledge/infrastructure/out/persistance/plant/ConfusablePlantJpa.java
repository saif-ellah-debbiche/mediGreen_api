package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.ConfusablePlantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface ConfusablePlantJpa extends JpaRepository<ConfusablePlantEntity, UUID> {
    @Query("""
    SELECT cp
    FROM ConfusablePlantEntity cp
    WHERE cp.plantId = :plantId
       OR cp.confusedWithPlantId = :plantId
""")
    List<ConfusablePlantEntity> findAllByPlantInvolved(@Param("plantId") UUID plantId);


    @Query("""
    SELECT DISTINCT
        CASE 
            WHEN cp.plantId = :plantId THEN cp.confusedWithPlantId
            ELSE cp.plantId
        END
    FROM ConfusablePlantEntity cp
    WHERE cp.plantId = :plantId
       OR cp.confusedWithPlantId = :plantId
""")
    List<UUID> findIdsAllByPlantInvolved(@Param("plantId") UUID plantId);


    @Modifying
    @Query("""
    DELETE FROM ConfusablePlantEntity cp
    WHERE (cp.plantId = :plantId AND cp.confusedWithPlantId IN :confusedWithIds)
       OR (cp.plantId IN :confusedWithIds AND cp.confusedWithPlantId = :plantId)
""")
    void deleteAllByPlantInvolved(
            @Param("plantId") UUID plantId,
            @Param("confusedWithIds") Set<UUID> confusedWithIds
    );


    void deleteAllByPlantIdInAndConfusedWithPlantIdIn(
            List<UUID> plantIds,
            List<UUID> otherPlantIds
    );


    @Modifying
    @Query("""
    DELETE FROM ConfusablePlantEntity c
    WHERE c.plantId = :p1 AND c.confusedWithPlantId = :p2
""")
    void deleteByPlantPair(UUID p1, UUID p2);


    @Modifying
    @Query("""
    DELETE FROM ConfusablePlantEntity c
    WHERE c.plantId = :plantId OR c.confusedWithPlantId = :plantId
""")
    void deleteAllByPlantId(UUID plantId);
}


