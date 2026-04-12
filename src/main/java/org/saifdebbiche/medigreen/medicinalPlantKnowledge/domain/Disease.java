package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;


@Getter
@Setter
public class Disease {


    private  DiseaseId diseaseId;
    private DiseaseName diseaseName;

    private String description;
    private List<String>  symptoms;
    private List<String> complications;
    private List<String> preventions;
    private List<Remedy.RemedyId> remedies;

    public Disease(DiseaseName diseaseName,
                   String symptomDescription,
                   List<String> symptoms,
                   List<String> complications,
                   List<String> preventions){
        this.diseaseName = diseaseName;
        this.description = symptomDescription;
        this.symptoms=symptoms;
        this.complications=complications;
        this.preventions=preventions;
    }

    public record DiseaseName(String diseaseName){
    }

    public record DiseaseId(UUID diseaseId){

    }
}
