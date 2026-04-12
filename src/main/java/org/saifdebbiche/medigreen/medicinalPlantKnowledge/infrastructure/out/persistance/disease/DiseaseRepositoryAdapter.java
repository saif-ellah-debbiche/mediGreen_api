package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.disease;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.DiseaseRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@RequiredArgsConstructor
public class DiseaseRepositoryAdapter implements DiseaseRepository {
    private final DiseaseInfraMapper diseaseInfraMapper;
    private final DiseaseJpaRepository diseaseJpaRepository;
    @Override
    public Disease save(Disease disease) {
        DiseaseEntity diseaseEntity = diseaseInfraMapper.fromDomain(disease);
        String searchableText = buildSearchableTsv(diseaseEntity);
        diseaseEntity.setSearchableText(searchableText);
        return diseaseInfraMapper.toDomain(diseaseJpaRepository.save(diseaseEntity));
    }

    public List<Disease> findByQuery(String query,int limit){
        List<DiseaseEntity> diseaseEntities = diseaseJpaRepository.normalSearch(query,limit);
        return diseaseInfraMapper.toDomain(diseaseEntities);
    }
    public List<Disease> fetchByPage(int rowsNumber, int offset) {
        Pageable pageable = PageRequest.of(offset, rowsNumber);
        return diseaseJpaRepository.findAll(pageable).stream().map(diseaseInfraMapper::toDomain).collect(Collectors.toList());
    }

    public void delete(UUID diseaseId){
        diseaseJpaRepository.deleteById(diseaseId);
    }

    private String buildSearchableTsv(DiseaseEntity disease) {
        return "name: %s. Symptom description: %s. complications: %s. Symptoms: %s. Preventions: %s"
                .formatted(
                        disease.getName(),
                        disease.getSymptomDescription(),
                        String.join(",",disease.getComplications()),
                        String.join(",",disease.getSymptoms()),
                        String.join(", ", disease.getPreventions())
                );
    }
}
