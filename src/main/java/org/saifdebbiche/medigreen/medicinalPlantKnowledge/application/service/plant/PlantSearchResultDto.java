package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PlantSearchResultDto {
    private PlantDto plant;
    private double score;

}
