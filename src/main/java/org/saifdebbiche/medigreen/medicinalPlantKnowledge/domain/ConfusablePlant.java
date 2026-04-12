package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@ToString
public class ConfusablePlant {
    private final UUID plantId;
    private final UUID otherPlantId;
    private final ConfusionReason reason;

    public ConfusablePlant(UUID plantId, UUID otherPlantId, ConfusionReason reason) {
        this.plantId = normalizeFirst(plantId, otherPlantId);
        this.otherPlantId = normalizeSecond(plantId, otherPlantId);
        this.reason = reason;
    }

    // enforce invariant: order always consistent
    private UUID normalizeFirst(UUID p1, UUID p2) {
        return p1.compareTo(p2) <= 0 ? p1 : p2;
    }

    private UUID normalizeSecond(UUID p1, UUID p2) {
        return p1.compareTo(p2) > 0 ? p1 : p2;
    }
}
