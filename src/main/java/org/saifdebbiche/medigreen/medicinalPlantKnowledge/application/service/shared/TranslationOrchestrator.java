package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.shared;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.saifdebbiche.medigreen.configuration.AppConfig;
import org.saifdebbiche.medigreen.configuration.LanguageConfig;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.translation.HugginfaceTranslation;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant.translation.PlantTranslationJpaRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TranslationOrchestrator {
    private List<String> supportedLanguages;
    @PostConstruct
    public void init() {
        supportedLanguages = appConfig.getSupportedLanguages().stream()
                .map(LanguageConfig::getCode)
                .collect(Collectors.toList());
    }
    private final HugginfaceTranslation hfSpaceClient;
    private final AppConfig appConfig;

    private static final String SEPARATOR  = "\n\n---\n\n";
    private static final String LIST_SEP   = " | ";
    public Map<String, Map<String, String>> translateFields(
            LinkedHashMap<String, String> fields,  // ordered field map
            String sourceLang
    ) {
        if (fields.isEmpty()) return Map.of();

        String combined  = String.join(SEPARATOR, fields.values());
        List<String> keys = new ArrayList<>(fields.keySet());

        Map<String, Map<String, String>> results = new HashMap<>();

            try {
                Map<String,String> translatedCombined;

                    translatedCombined = hfSpaceClient.translateToMultiple(
                            combined, sourceLang, supportedLanguages
                    );

                for(String lang: supportedLanguages) {
                    results.put(lang, splitBack(translatedCombined.get(lang), keys));
                }
            } catch (Exception e) {
                log.error("❌ Translation failed for langs {}: {}",supportedLanguages , e.getMessage());
            }
        return results;
    }

    public String getListSep(){
        return LIST_SEP;
    }

    public List<String> getSupportedLanguages(){
        return supportedLanguages;
    }

    public String detectLanguage(String text) {
        try {
            return hfSpaceClient.detectLanguage(text);
        } catch (Exception e) {
            log.warn("⚠️ Detection failed, defaulting to auto");
            return "auto";
        }
    }



    private Map<String, String> splitBack(String combined, List<String> keys) {
        String[] parts  = combined.split(SEPARATOR);
        List<String> cleaned = Arrays.stream(parts)
                .map(String::trim)
                .collect(Collectors.toList());

        Map<String, String> result = new HashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            result.put(keys.get(i), i < cleaned.size() ? cleaned.get(i) : "");
        }
        return result;
    }

}
