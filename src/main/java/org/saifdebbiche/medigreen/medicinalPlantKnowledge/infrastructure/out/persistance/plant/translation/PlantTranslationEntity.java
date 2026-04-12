package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.jmolecules.ddd.annotation.Identity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "plant_translations",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"plant_id", "language"}
        ))
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlantTranslationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(name = "plant_id", nullable = false)
    private UUID plantId;

    @Column(nullable = false, length = 10)
    private String language;


    private String plantName;
    @Column(length = 1000)
    private String description;
    @Column(length = 1000)
    private String commonNames;
    private String sourceLanguage;
    private boolean autoTranslated;
    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
    public void setCommonNames(List<String> commonNames){
        String keywordsString = String.join(", ", commonNames);
        this.commonNames=keywordsString;
    }
    public List<String> getCommonNames(){
        if(this.commonNames==null){
            return new ArrayList<>();
        }
       return List.of(this.commonNames.split(","));
    }
}
