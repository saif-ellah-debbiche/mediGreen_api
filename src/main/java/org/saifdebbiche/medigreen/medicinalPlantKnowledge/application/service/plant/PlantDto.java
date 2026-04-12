package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import lombok.*;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Getter
@Setter
@NoArgsConstructor
@ToString
@Builder
@AllArgsConstructor
public class PlantDto {
    private UUID id;
    private String name;
    private String scientificName;
    private String language;
    private List<String> commonNames;
    private List<String> keywords;
    private List<ConfusablePlantDto> similarPlants;
    private String description;
    private String imageUrl;

    public static PlantDto fromDomain(Plant plant){
        PlantDto plantDto= new PlantDto();
        plantDto.setId(plant.getPlantId().planId());
        plantDto.setDescription(plant.getDescription());
        plantDto.setCommonNames(plant.getCommonNames().stream().toList());
        plantDto.setScientificName(plant.getScientificName().scientificName());
        plantDto.setImageUrl(plant.getImageUrl());
        return plantDto;

    }
}
