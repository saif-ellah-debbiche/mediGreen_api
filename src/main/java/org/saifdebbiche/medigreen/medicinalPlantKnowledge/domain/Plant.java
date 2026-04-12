package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
@Getter
@Setter
@ToString
public class Plant {
    private PlantId plantId;
    private ScientificName scientificName;
    private String name;
    private Set<String> commonNames;

    private String description;

    private String imageUrl;

    private Set<Disease.DiseaseId> affectedDiseases;
    private Set<String> sideEffects;


    public Plant(PlantId id, String name, Plant.ScientificName scientificName, List<String> commonNames, String description, String imageUrl){
        this.commonNames = new HashSet<>();
        this.plantId=id;
        this.name = name;
        updateCommonNames(commonNames);
        this.scientificName = scientificName;
        this.imageUrl=imageUrl;
        this.description=description;
    }
    public Plant(PlantId id,Plant.ScientificName scientificName, String imageUrl){
        this.commonNames = new HashSet<>();
        this.plantId=id;
        this.scientificName = scientificName;
        this.imageUrl=imageUrl;
    }

    public static Plant toPlant(PlantId id,
                                String plantName,
                                Plant.ScientificName scientificName,
                                List<String> commonNames,
                                String description,
                                String imageUrl) {
        return new Plant(id,plantName,scientificName,commonNames,description,imageUrl);
    }




    public Plant update(
            String plantName,
            String scientificName,
            List<String> commonNames,
            String description
    ){
        rename(plantName);
        changeScientificName(scientificName);
        updateDescription(description);
        updateCommonNames(commonNames);
        return this;
    }


    private void updateCommonNames(List<String> commonNames){
        if(this.commonNames==null){
            this.commonNames=new HashSet<>();
        }
        for(String commonName : commonNames){
        addCommonName(commonName);
        }
        for(String commonName : commonNames){
            if(!this.commonNames.contains(commonName)){
                removeCommonName(commonName);
            }
        }
    }
    public void rename(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Plant name cannot be empty");
        }
        this.name = newName;
    }

    public void updateDescription(String newDescription) {
        if (newDescription == null || newDescription.length() < 10) {
            throw new IllegalArgumentException("Description too short,description is used for improving the plant searching, it should be relevant and contains the plant important info  ");
        }
        this.description = newDescription;
    }

    public void changeScientificName(String newScientificName) {
        if (this.scientificName.scientificName().equalsIgnoreCase(newScientificName)) {
            return;
        }

        if (!isValidScientificName(newScientificName)) {
            throw new IllegalArgumentException("Invalid scientific name format");
        }

        this.scientificName = new ScientificName(newScientificName);
    }

    public void addCommonName(String commonName) {
        if (commonName == null || commonName.isBlank()) return;
        commonNames.add(commonName.toLowerCase());
    }

    public void removeCommonName(String commonName) {
        commonNames.remove(commonName);
    }



    private boolean isValidScientificName(String name) {
        return name.matches("^[A-Z][a-z]+\\s[a-z]+$"); // simple rule
    }

    public static record PlantId(UUID planId){

    }

    public record ScientificName(String scientificName){
    }

}
