package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.disease;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event.DiseaseTranslationEvent;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.DiseaseRepository;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

@RequiredArgsConstructor
public class DiseaseQueryService {
    private final DiseaseRepository diseaseRepository;
    private final ApplicationEventPublisher eventPublisher ;


    public DiseaseDto createDisease(String diseaseName,
                                    String symptomDescription,
                                    List<String> symptoms,
                                    List<String> complications,
                                    List<String> preventions){
        Disease newDisease = diseaseRepository.save(new Disease(new Disease.DiseaseName( diseaseName),symptomDescription,symptoms,complications,preventions));
        eventPublisher.publishEvent(new DiseaseTranslationEvent(newDisease));
        return DiseaseDto.fromDomain(newDisease);
    }

}
