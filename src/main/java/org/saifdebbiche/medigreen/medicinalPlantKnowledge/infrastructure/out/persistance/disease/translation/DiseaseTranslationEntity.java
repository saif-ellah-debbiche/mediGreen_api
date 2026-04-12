package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.disease.translation;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "disease_translations",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"disease_id", "language"}
        )
)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiseaseTranslationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "disease_id", nullable = false)
    private UUID diseaseId;

    @Column(nullable = false, length = 10)
    private String language;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ElementCollection
    @CollectionTable(
            name = "disease_translation_symptoms",
            joinColumns = @JoinColumn(name = "translation_id")
    )
    private List<String> symptoms;

    @ElementCollection
    @CollectionTable(
            name = "disease_translation_complications",
            joinColumns = @JoinColumn(name = "translation_id")
    )
    private List<String> complications;

    @Column(columnDefinition = "TEXT")
    private String preventions;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


    public List<String> getPreventions(){
        if(this.preventions!=null){
            return List.of(this.preventions.split(","));
        }
        return new ArrayList<>();
    }
}
