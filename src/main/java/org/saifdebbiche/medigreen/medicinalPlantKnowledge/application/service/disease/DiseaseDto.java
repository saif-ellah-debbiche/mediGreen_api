package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.disease;


import lombok.Data;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;

import java.util.UUID;

@Data
public class DiseaseDto {
    private UUID diseaseId;
    private String diseaseName;
    private String symptomDescription;
    public static DiseaseDto fromDomain(Disease disease){
        DiseaseDto diseaseDto = new DiseaseDto();
        diseaseDto.setDiseaseId(disease.getDiseaseId().diseaseId());
        diseaseDto.setDiseaseName(disease.getDiseaseName().diseaseName());
        diseaseDto.setSymptomDescription(disease.getDescription());
        return diseaseDto;
    }

}
