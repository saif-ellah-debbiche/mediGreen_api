package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search;

import jakarta.persistence.*;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Array;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;
import org.jmolecules.ddd.annotation.Identity;

import java.util.*;

@Entity
@Table(name = "plant_embeddings",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"plant_id"}
        )
)
@Setter
@ToString
public class PlantEmbedding {
    @Identity
    @Id
    @UuidGenerator
    private UUID Id;

    @Column(name = "plant_id")
    private UUID plantId;

    @Column
    @JdbcTypeCode(SqlTypes.VECTOR)
    @Array(length = 384)
    private float[] embedding;


    @Column
    private String keywords;
    // Optional: store searchable text
    @Column(columnDefinition = "text")
    private String searchableText;

    @Column(columnDefinition = "tsvector", insertable = false, updatable = false)
    private String searchableTsv;

    @PrePersist
    @PreUpdate
    public void prepareSearchableText() {
        if (searchableText != null) {
            searchableText = searchableText
                    .toLowerCase()
                    .replaceAll("[^a-zA-Z0-9\\u0600-\\u06FF ]", " ");
        }
    }


    public PlantEmbedding() {}

    public PlantEmbedding(UUID plantId, float[] embedding, String searchableText) {
        this.plantId = plantId;
        this.embedding = embedding;
        this.searchableText = searchableText;
    }

    public UUID getPlantId() { return plantId; }
    public float[] getEmbedding() { return embedding; }
    public String getSearchableText() { return searchableText; }
    public void setKeywords(Set<String> keywords){
        String keywordsString = String.join(", ", keywords);
        this.keywords=keywordsString;
    }
    public ArrayList<String> getKeywords(){
        if(this.keywords==null) return new ArrayList();
        return  new ArrayList<>(List.of(this.keywords.split(",")));
    }

}
