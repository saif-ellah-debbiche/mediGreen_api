package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.*;
import org.jmolecules.ddd.annotation.Identity;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
@ToString
@Table(name = "plant")
public class PlantEntity {
    @Identity
    @Id
    @UuidGenerator
    private UUID id;

    @Embedded
    private Plant.ScientificName scientificName;

    private String plantName;
    @Column(length = 1000)
    private String description;
    @Column(length = 1000)
    private String commonNames;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    private String imageUrl;
    public void setCommonNames(List<String> commonNames){
        String keywordsString = String.join(", ", commonNames);
        this.commonNames=keywordsString;
    }
    public List<String> getCommonNames(){
        if(commonNames==null) return new ArrayList<>();
        return List.of(this.commonNames.split(","));
    }




}
