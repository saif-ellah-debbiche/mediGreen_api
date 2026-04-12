package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(
name = "plant_confusions",
uniqueConstraints = @UniqueConstraint(
        columnNames = {"plant_id","confused_with_plant_id"}
)
)
@NoArgsConstructor
@Getter
@Setter
public class ConfusablePlantEntity {
    @Id
    @GeneratedValue
    private Long id;
    private UUID plantId;

    @Column(name = "confused_with_plant_id")
    private UUID confusedWithPlantId;

    private String reason;

    public ConfusablePlantEntity(UUID p1, UUID p2, String reason) {
        if (p1.equals(p2)) {
            throw new IllegalArgumentException("A plant cannot be confused with itself");
        }

        // normalize order (VERY IMPORTANT)
        if (p1.compareTo(p2) <= 0) {
            this.plantId = p1;
            this.confusedWithPlantId = p2;
        } else {
            this.plantId = p2;
            this.confusedWithPlantId = p1;
        }

        this.reason = reason;
    }
}
