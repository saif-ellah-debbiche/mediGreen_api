package org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain;

import java.util.List;
import java.util.UUID;

public class Remedy {

    private RemedyId id;
    private List<Plant.PlantId> usedPlants;
    private UsageInstructions instructions;


    public boolean isSafeForPregnancy() {
        // Complex logic based on the instructions
        return this.instructions.isSafeForPregnancy();
    }

    public class UsageInstructions {
        private String partOfPlantUsed;
        private String preparationMethod;
        private String dosage;
        private  boolean isSafeForPregnancy(){
            return false;
        };
    }
    public record RemedyId(UUID remedyId){

    }


}
