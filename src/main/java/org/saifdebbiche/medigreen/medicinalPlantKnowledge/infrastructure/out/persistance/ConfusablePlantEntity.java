package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plant_confusions")
@NoArgsConstructor
@Getter
public class ConfusablePlantEntity {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "plant_id")
    private PlantEntity plant;

    @ManyToOne
    @JoinColumn(name = "confused_with_id")
    private PlantEntity confusedWith;

    private String reason;


}
