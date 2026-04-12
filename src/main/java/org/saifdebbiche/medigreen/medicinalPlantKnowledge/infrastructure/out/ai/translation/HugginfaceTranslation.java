package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.translation;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.*;


@Service
@RequiredArgsConstructor
public class HugginfaceTranslation{
    private static final Logger log = LoggerFactory.getLogger(HugginfaceTranslation.class);

    private final WebClient webClient;

    @Value("${huggingface.token}")
    private String hangingFaceToken;

    @Value("${huggingface.space.url}")
    private String hangingFaceUrl;

    // ✅ HF Space deep_translator — fallback
    public Map<String, String> translateToMultiple(
            String text,
            String sourceLang,
            List<String> targetLangs
    ) {
       return callTranslateApi(text,sourceLang,targetLangs);

       }


    private String callTranslateApi(String text, String sourceLang, String targetLang) {
        Map<String, String> body = Map.of(
                "text", text,
                "target_lang", targetLang,
                "source_lang", sourceLang
        );

        Map response = webClient.post()
                .uri(hangingFaceUrl + "/translate")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .timeout(Duration.ofSeconds(60))
                .block();

        return (String) response.get("translated_text");
    }
    private Map<String,String> callTranslateApi(String text, String sourceLang, List<String> targetLangs) {
        Map<String, Object> body = Map.of(
                "text", text,
                "target_langs", targetLangs,
                "source_lang", sourceLang
        );

        Map response = webClient.post()
                .uri(hangingFaceUrl + "/translate/multiple")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .timeout(Duration.ofSeconds(60))
                .block();

        return (Map<String,String>) response.get("translations");
    }

    // =========================
    // DETECT LANGUAGE
    // =========================
    public String detectLanguage(String text) {
        try {
            Map<String, String> body = Map.of("text", text);
            Map response = webClient.post()
                    .uri(hangingFaceUrl + "/detect")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .timeout(Duration.ofSeconds(10))
                    .block();
            return (String) response.get("detected_lang");
        } catch (Exception e) {
            log.warn("⚠️ Language detection failed, defaulting to 'auto'");
            return "auto";
        }
    }

}
