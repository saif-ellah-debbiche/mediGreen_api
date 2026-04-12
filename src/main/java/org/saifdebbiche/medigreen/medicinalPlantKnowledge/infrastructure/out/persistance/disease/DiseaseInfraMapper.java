package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.disease;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DiseaseInfraMapper {

    public DiseaseEntity fromDomain(Disease disease){
        DiseaseEntity diseaseEntity = new DiseaseEntity();
        diseaseEntity.setId(disease.getDiseaseId().diseaseId());
        diseaseEntity.setSymptomDescription(diseaseEntity.getSymptomDescription());
        diseaseEntity.setName(disease.getDiseaseName().diseaseName());
        diseaseEntity.setComplications(disease.getComplications());
        diseaseEntity.setPreventions(disease.getPreventions());
        diseaseEntity.setSymptoms(disease.getSymptoms());
        return diseaseEntity;

    }
    public Disease toDomain(DiseaseEntity diseaseEntity){
        return new Disease(
                new Disease.DiseaseName(diseaseEntity.getName()),
                diseaseEntity.getSymptomDescription(),
                diseaseEntity.getSymptoms(),
                diseaseEntity.getComplications(),
                diseaseEntity.getPreventions()
        );
    }
    public List<Disease> toDomain(List<DiseaseEntity> diseaseEntities){
        List<Disease> diseases = new ArrayList<>();
        for(DiseaseEntity diseaseEntity:diseaseEntities){
            diseases.add(toDomain(diseaseEntity));
        }
        return diseases;
    }


}
