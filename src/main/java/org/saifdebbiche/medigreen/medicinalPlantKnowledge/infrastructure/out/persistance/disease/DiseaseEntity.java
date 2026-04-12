package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.disease;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;
import org.jmolecules.ddd.annotation.Identity;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "disease")
@Getter
@Setter
public class DiseaseEntity {
    @Identity
    @Id
    @UuidGenerator
    private UUID id;
    private String name;

    private String symptomDescription;
    private String searchableText;
    @Column(length = 10000)
    private String symptoms;
    @Column(length = 10000)
    private String complications;

    @Column(length = 10000)
    private String preventions;


    public List<String> getSymptoms(){
        if(symptoms==null) return new ArrayList<>();
        return List.of(symptoms.split(","));
    }

    public List<String> getComplications(){
        if(complications==null) return new ArrayList<>();
        return List.of(complications.split(","));
    }

    public List<String> getPreventions(){
        if(preventions==null) return new ArrayList<>();
        return List.of(preventions.split(","));
    }

    public void setSymptoms(List<String> symptoms){
        this.symptoms= String.join(", ", symptoms);
    }
    public void setComplications(List<String> complications){
        this.complications= String.join(", ", complications);
    }public void setPreventions(List<String> preventions){
        this.preventions= String.join(", ", preventions);
    }

}
