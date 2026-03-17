package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.Set;
import java.util.UUID;
@Getter
@Setter
@ToString
public class Plant {
    private PlantId plantId;
    private ScientificName scientificName;
    private List<CommonName> commonNames;

    private String description;

    private String imageUrl;

    private List<ConfusablePlant> confusablePlants;
    List<Disease.DiseaseId> affectedDiseases;


    public Plant(PlantId id,Plant.ScientificName scientificName,List<CommonName> commonNames, String description,List<ConfusablePlant> confusablePlants, String imageUrl){
        this.plantId=id;
        this.commonNames=commonNames;
        this.scientificName = scientificName;
        this.imageUrl=imageUrl;
        this.confusablePlants = confusablePlants;
        this.description=description;
    }

    public static Plant toPlant(PlantId id,Plant.ScientificName scientificName,List<CommonName> commonNames, String description,List<ConfusablePlant> confusablePlants, String imageUrl) {
        return new Plant(id,scientificName,commonNames,description,confusablePlants,imageUrl);
    }

    public static record PlantId(UUID planId){

    }

    public record ScientificName(String scientificName){
    }

    public record CommonName(
            String name,
            String region
    ) {}
}
