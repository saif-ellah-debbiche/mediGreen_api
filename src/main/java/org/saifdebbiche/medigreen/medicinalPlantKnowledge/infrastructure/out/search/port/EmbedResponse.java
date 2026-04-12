package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@ToString
public class EmbedResponse {
    private int dimension;
    private float[] embedding;
    private List<String> usedKeywords = new ArrayList<>();
    private String translatedDescription;
}
