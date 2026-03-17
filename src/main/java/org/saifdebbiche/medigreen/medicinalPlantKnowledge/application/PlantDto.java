package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application;

import lombok.NoArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;


@Getter
@Setter
@NoArgsConstructor
public class PlantDto {
    private UUID plantId;
    private String scientificName;
    private Set<CommonNameDto> commonNames;

    private String description;

    private String imageUrl;

    public static PlantDto fromDomain(Plant plant){
        PlantDto plantDto= new PlantDto();
        plantDto.setPlantId(plant.getPlantId().planId());
        plantDto.setDescription(plant.getDescription());
        plantDto.setCommonNames(plant.getCommonNames().stream().map(CommonNameDto::fromDomain).collect(Collectors.toSet()));
        plantDto.setScientificName(plant.getScientificName().scientificName());
        return plantDto;

    }
}
