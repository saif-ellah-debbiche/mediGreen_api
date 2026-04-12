package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.event;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.event.PlantIndexingEvent;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantSearchService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.event.PlantCreatedEvent;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class PlantIndexingListener {
    private final PlantSearchService plantSearchService;

    public PlantIndexingListener(PlantSearchService plantSearchService) {
        this.plantSearchService = plantSearchService;
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handlePlantCreated(PlantIndexingEvent event) {
        System.out.println("embeding event is "+event);
        plantSearchService.indexPlant(event.getPlant(),event.getKeywords());
    }


}
