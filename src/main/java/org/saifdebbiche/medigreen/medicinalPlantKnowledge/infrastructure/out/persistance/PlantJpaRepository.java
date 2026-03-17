package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlantJpaRepository extends JpaRepository<PlantEntity, UUID> {
    Optional<PlantEntity> findByScientificName(String scientificName);


    Page<PlantEntity> findAll(Pageable pageable);

    @Query("""
    SELECT DISTINCT p FROM PlantEntity p
    LEFT JOIN p.commonNames cn
    WHERE LOWER(cn.name) LIKE LOWER(CONCAT(:queryText, '%'))
    OR LOWER(p.scientificName) LIKE LOWER(CONCAT('%', :queryText, '%'))
    OR LOWER(p.description) LIKE LOWER(CONCAT('%', :queryText, '%'))
    """)
    List<PlantEntity> searchPlantContains(@Param("queryText") String text, Pageable pageable);

@Query(value = """
SELECT *
FROM plant
ORDER BY embedding <-> :embedding
LIMIT COALESCE(:limit, 5)
""", nativeQuery = true)
    List<Plant> searchSimilar(@Param("embedding") Float[] embedding,int limit);


    @Query("""
        SELECT COUNT(p)
        FROM PlantEntity p
        WHERE p.id IN :ids
    """)
    long countExistingByIds(List<UUID> ids);
}
