package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.embeding;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class EmbedResponse {
    private int dimension;
    private float[] embedding;
}
