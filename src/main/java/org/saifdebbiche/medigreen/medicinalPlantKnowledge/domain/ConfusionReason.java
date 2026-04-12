package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.STRING)
public enum ConfusionReason {
    SIMILAR_LEAVES,
    SIMILAR_FLOWERS,
    SIMILAR_FRUITS,
    SAME_COMMON_NAME,
    LOOK_ALIKE,
    SAME_USAGE
}
