package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlantSearchJpaAdapter extends JpaRepository<PlantEmbedding, UUID> {

    @Query(value = """
    SELECT plant_id,
           CASE 
               WHEN searchable_tsv @@ plainto_tsquery('simple', :query) THEN 1
               ELSE 2
           END as priority
    FROM plant_embeddings
    WHERE 
        searchable_tsv @@ plainto_tsquery('simple', :query)
        OR searchable_text ILIKE CONCAT('%', :query, '%')
    ORDER BY priority
    LIMIT :limit
""", nativeQuery = true)
    List<UUID> normalSearch(@Param("query") String query,@Param("limit") int limit);


    @Query(value = """
    SELECT 
        plant_id AS plantId,
        1 - (embedding <=> CAST(:embedding AS vector)) AS score
    FROM plant_embeddings
    WHERE embedding <=> CAST(:embedding AS vector) < :threshold
    ORDER BY embedding <=> CAST(:embedding AS vector)
    LIMIT :limit
    """, nativeQuery = true)
    List<PlantSearchProjection> advancedAISearchRaw(
            @Param("embedding") String embedding,
            @Param("threshold") double threshold,
            @Param("limit") int limit
    );
    @Query(value = """
SELECT searchable_text, embedding <=> CAST(:queryVec AS vector) AS distance
FROM plant_embeddings
ORDER BY distance
""", nativeQuery = true)
    List<Object[]> logSimilarities(
            @Param("queryVec") String queryVec,
            @Param("threshold") double threshold,
            @Param("limit") int limit
    );

    @Query("""
    SELECT  p.keywords FROM PlantEmbedding p
    WHERE p.plantId = :id
""")
    String getKeywords(@Param("id") UUID id);


    Optional<PlantEmbedding> findByPlantId(UUID plantId);


}


