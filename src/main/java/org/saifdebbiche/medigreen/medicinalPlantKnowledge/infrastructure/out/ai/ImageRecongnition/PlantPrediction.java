package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.ImageRecongnition;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlantPrediction {
    private float score;
    private String scientificName;        // e.g. "Aloe vera"
    private String scientificNameFull;    // e.g. "Aloe vera (L.) Burm.f."
    private List<String> commonNames;     // e.g. ["Aloe vera", "Burn plant"]

    // Taxonomy
    private String genus;
    private String family;

    // GBIF link for extra info
    private String gbifId;

    // Reference image from PlantNet
    private String imageUrl;
}
