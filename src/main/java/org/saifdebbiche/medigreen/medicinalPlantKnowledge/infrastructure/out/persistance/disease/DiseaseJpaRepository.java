package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.disease;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface DiseaseJpaRepository extends JpaRepository<DiseaseEntity, UUID> {

    @Query(value = """
    SELECT *
    FROM disease d
    WHERE 
        d.searchable_tsv @@ plainto_tsquery('simple', :query)
        OR d.searchable_text ILIKE CONCAT('%', :query, '%')
    ORDER BY 
        CASE 
            WHEN d.searchable_tsv @@ plainto_tsquery('simple', :query) THEN 1
            ELSE 2
        END,
        ts_rank(d.searchable_tsv, plainto_tsquery('simple', :query)) DESC
    LIMIT :limit
""", nativeQuery = true)
    List<DiseaseEntity> normalSearch(@Param("query") String query,
                                     @Param("limit") int limit);
}