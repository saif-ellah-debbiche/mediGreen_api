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

    private String SymptomDescription;
    private List<Remedy.RemedyId> remedies;

    public record DiseaseName(String ScientificName){
    }

    public record DiseaseId(UUID diseaseId){

    }
}
