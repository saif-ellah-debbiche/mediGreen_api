package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;

@Data
@AllArgsConstructor
public class DiseaseTranslationEvent {
    private Disease disease;
}
