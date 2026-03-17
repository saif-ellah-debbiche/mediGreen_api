package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;
import org.jmolecules.ddd.annotation.Identity;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class PlantEntity {
    @Identity
    @Id
    @UuidGenerator
    private UUID id;

    @Embedded
    private Plant.ScientificName scientificName;

    @ElementCollection
    @CollectionTable(name = "plant_common_names")
    private List<CommonNameEmbeddable> commonNames;

    @OneToMany(mappedBy = "plant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConfusablePlantEntity> confusions;

    private String description;

    private String imageUrl;

    @Column(columnDefinition = "vector(384)")
    @JdbcTypeCode(SqlTypes.ARRAY)
    private Float[] embedding;


}
