package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.exception;

import java.util.UUID;

public class TranslationNotFoundException extends RuntimeException {
    public TranslationNotFoundException(UUID id,String lang) {
        super("Translation not found for plant id: " + id);
    }
}