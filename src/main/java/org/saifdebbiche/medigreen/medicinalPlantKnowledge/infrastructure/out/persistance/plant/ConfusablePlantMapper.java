package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusionReason;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.ConfusablePlantEntity;
import org.springframework.stereotype.Component;

@Component
public class ConfusablePlantMapper {
    public ConfusablePlant toDomain(ConfusablePlantEntity e) {
        return new ConfusablePlant(
                e.getPlantId(),
                e.getConfusedWithPlantId(),
                ConfusionReason.valueOf(e.getReason())
        );
    }

    public ConfusablePlantEntity toEntity(ConfusablePlant d) {
        ConfusablePlantEntity e = new ConfusablePlantEntity();
        e.setPlantId(d.getPlantId());
        e.setConfusedWithPlantId(d.getOtherPlantId());
        if(d.getReason()!=null){
            e.setReason(d.getReason().name());
        }
        return e;
    }
}
