package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class EmbedRequest {
    private String type;

    private String scientific_name;
    private String name;
    private List<String> common_names;
    private List<String> keywords;
    private List<String> target_diseases;
    private String description;
    private String translatedDescription;

    private String text;
}
