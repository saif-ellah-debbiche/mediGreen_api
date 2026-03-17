package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.embeding;

public interface EmbeddingService {
    Float[] getEmbedding(String text);
}
