package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event.PlantTranslationEvent;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.TranslationService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.PlantTranslationService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.PlantTranslationRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class PlantTranslationListener {
private final PlantTranslationService translationService;
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handlePlantTranslation(PlantTranslationEvent event) {
        translationService.translatePlant(event.getPlant());
    }
}
