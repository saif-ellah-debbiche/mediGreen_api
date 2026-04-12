package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.disease;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Disease;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.DiseaseTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.DiseaseTranslationRepository;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.shared.TranslationOrchestrator;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DiseaseTranslationService {
    private final DiseaseTranslationRepository translationRepo;
    private final TranslationOrchestrator orchestrator;

    public void translateDisease(Disease disease) {
        String sourceLang = orchestrator.detectLanguage(
                disease.getDescription() != null
                        ? disease.getDescription()
                        : disease.getDiseaseName().diseaseName()
        );
        LinkedHashMap<String, String> fields = buildFields(disease);
        // Generic translation — reuses same logic
        Map<String, Map<String, String>> translated =
                orchestrator.translateFields(fields, sourceLang);

        // Save per language
        translated.forEach((lang, fieldMap) -> {
            DiseaseTranslation t = buildTranslation(disease.getDiseaseId(), lang, fieldMap);
            translationRepo.findByDiseaseIdAndLanguage(disease.getDiseaseId().diseaseId(), lang)
                    .ifPresentOrElse(
                            existing -> { update( existing, t,sourceLang); translationRepo.save(existing); },
                            () -> {
                                if(t.getLanguage().equals(sourceLang)){
                                    t.setAutoTranslated(false);
                                }else{
                                    t.setAutoTranslated(true);
                                }
                                translationRepo.save(t);
                            }
                    );
        });

        log.info("✅ Disease '{}' translated to {} languages",
                disease.getDiseaseName(), translated.size());
    }

    private  LinkedHashMap<String, String> buildFields(Disease disease){
        LinkedHashMap<String, String> fields = new LinkedHashMap<>();
        if (hasText(disease.getDiseaseName().diseaseName()))
            fields.put("name", disease.getDiseaseName().diseaseName());
        if (hasText(disease.getDescription()))
            fields.put("description", disease.getDescription());
        if (disease.getSymptoms() != null && !disease.getSymptoms().isEmpty())
            fields.put("symptoms", String.join(orchestrator.getListSep(), disease.getSymptoms()));
        if (disease.getComplications() != null && !disease.getComplications().isEmpty())
            fields.put("complications", String.join(orchestrator.getListSep(), disease.getComplications()));
        if (disease.getPreventions()!=null&&!disease.getPreventions().isEmpty())
            fields.put("prevention", String.join(",",disease.getPreventions()));
        return fields;
    }

    private DiseaseTranslation buildTranslation(
            Disease.DiseaseId diseaseId, String lang, Map<String, String> fields
    ) {
        return DiseaseTranslation.builder()
                .diseaseId(diseaseId)
                .language(lang)
                .diseaseName(new Disease.DiseaseName(fields.getOrDefault("name", "")))
                .description(fields.getOrDefault("description", ""))
                .symptoms(splitList(fields.getOrDefault("symptoms", "")))
                .complications(splitList(fields.getOrDefault("complications", "")))
                .preventions(List.of(fields.getOrDefault("prevention", "").split(",")))
                .build();
    }

    private void update(DiseaseTranslation existing, DiseaseTranslation updated,String sourceLang) {
        if(existing.getLanguage().equals(sourceLang)){
            existing.setAutoTranslated(false);
        }else{
            existing.setAutoTranslated(true);
        }
        existing.setDiseaseName(new Disease.DiseaseName(updated.getDiseaseName().diseaseName()));
        existing.setDescription(updated.getDescription());
        existing.setSymptoms(updated.getSymptoms());
        existing.setComplications(updated.getComplications());
        existing.setPreventions(updated.getPreventions());
    }

    private List<String> splitList(String value) {
        if (value == null || value.isBlank()) return List.of();
        return Arrays.stream(value.split("\\|"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }
}
