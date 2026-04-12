package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant;

import aj.org.objectweb.asm.commons.InstructionAdapter;
import io.netty.handler.codec.http2.Http2Connection;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.shared.TranslationOrchestrator;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.PlantTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.PlantTranslationRepository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationEntity;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlantTranslationService {
    private final PlantTranslationRepository plantTranslationRepository;
    private final TranslationOrchestrator orchestrator;

    public void translatePlant(Plant plant) {
        String sourceLang = orchestrator.detectLanguage(
                plant.getDescription() != null
                        ? plant.getDescription()
                        : plant.getName()
        );        log.info("🌿 Translating plant '{}' from '{}' to {}",
                plant.getScientificName(), sourceLang, orchestrator.getSupportedLanguages());
        // Build combined text from plant fields
        LinkedHashMap<String, String> fields = buildFields(plant);

        System.out.println("fields are "+fields);

        Map<String, Map<String, String>> translated =
                orchestrator.translateFields(fields, sourceLang);

        translated.forEach((lang, fieldMap) -> {
            PlantTranslation t = buildTranslation(plant.getPlantId(),lang,fieldMap);
            System.out.println("translation is "+t);
            System.out.println("lang is  "+lang);
            plantTranslationRepository.findByPlantIdAndLanguage(plant.getPlantId().planId(), lang)
                    .ifPresentOrElse(
                            existing -> {
                                updateTranslation( existing, t,sourceLang);
                                plantTranslationRepository.save(existing);
                                },
                            () -> {
                                if(t.getLanguage().equals(sourceLang)){
                                    t.setAutoTranslated(false);
                                }else{
                                    t.setAutoTranslated(true);
                                }
                                plantTranslationRepository.save(t);
                            }
                    );
        });

        log.info("✅ Plant '{}' translated to {} languages",
                plant.getName(), translated.size());
            }

    private PlantTranslation buildTranslation(Plant.PlantId plantId, String lang, Map<String, String> fields) {
        return PlantTranslation.builder()
                .plantId(plantId)
                .language(lang)
                .plantName(fields.getOrDefault("name", ""))
                .description(fields.getOrDefault("description", ""))
                .commonNames(List.of(fields.getOrDefault("commonNames", "").split(",")))
                .build();

    }

    // =========================
    // Build combined string from plant fields
    // =========================
    private LinkedHashMap<String, String> buildFields(Plant plant) {
        LinkedHashMap<String, String> fields = new LinkedHashMap<>();

        // Add only non-empty fields — order matters for splitting back
        if (hasText(plant.getName()))
            fields.put("name", plant.getName());
        if (hasText(plant.getDescription()))
            fields.put("description", plant.getDescription());
        if (plant.getCommonNames() != null && !plant.getCommonNames().isEmpty())
            fields.put("commonNames", String.join(orchestrator.getListSep(), plant.getCommonNames()));
//        if (plant.getTargetDiseases() != null && !plant.getTargetDiseases().isEmpty())
//            fields.put("targetDiseases", String.join(LIST_SEP, plant.getTargetDiseases()));
//        if (hasText(plant.getPreparation()))
//            fields.put("preparation", plant.getPreparation());
//        if (hasText(plant.getSideEffects()))
//            fields.put("sideEffects", plant.getSideEffects());

        return fields;
    }

    // =========================
    // Split translated text back into PlantTranslation entity
    // =========================


    private void updateTranslation(PlantTranslation existing, PlantTranslation updated,String sourceLang) {
        if(existing.getLanguage().equals(sourceLang)){
            existing.setAutoTranslated(false);
        }else{
            existing.setAutoTranslated(true);
        }
        existing.setPlantName(updated.getPlantName());
        existing.setDescription(updated.getDescription());
//        existing.setPreparation(updated.getPreparation());
//        existing.setSideEffects(updated.getSideEffects());
        existing.setCommonNames(updated.getCommonNames());
//        existing.setTargetDiseases(updated.getTargetDiseases());
    }

    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }


    public Optional<PlantTranslation> findByPlantIdAndLanguage(UUID plantId, String language) {
        return plantTranslationRepository.findByPlantIdAndLanguage(plantId,language);
    }

    public List<PlantTranslation> findAllByPlantId(UUID plantId) {
        return plantTranslationRepository.findAllByPlantId(plantId);
    }

    public void deleteAllByPlantId(UUID plantId) {
        plantTranslationRepository.deleteAllByPlantId(plantId);
    }

    public List<PlantTranslation> findAllByPlantIdInAndLanguage(List<UUID> ids, String lang) {
        return plantTranslationRepository.findAllByPlantIdInAndLanguage(ids,lang);
    }
}
