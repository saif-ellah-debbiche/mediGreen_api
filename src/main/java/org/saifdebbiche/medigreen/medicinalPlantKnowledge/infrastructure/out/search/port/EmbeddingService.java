package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port;

public interface EmbeddingService {
    EmbedResponse embed(EmbedRequest request);

}
