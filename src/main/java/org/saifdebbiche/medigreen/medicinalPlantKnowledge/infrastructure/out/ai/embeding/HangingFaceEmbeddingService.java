package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.embeding;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.EmbedRequest;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.EmbedResponse;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.search.port.EmbeddingService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HangingFaceEmbeddingService implements EmbeddingService {

    @Value("${huggingface.token}")
    private String hangingFaceToken;

    @Value("${huggingface.embede.url}")
    private String hangingFaceUrl;

    private final WebClient webClient;


    @Override
    public EmbedResponse embed(EmbedRequest embedRequest) {
        EmbedResponse response =
                webClient.post()
                        .uri(hangingFaceUrl)
                        .header("Authorization", "Bearer " + hangingFaceToken)
                        .bodyValue(embedRequest)
                        .retrieve()
                        .bodyToMono(EmbedResponse.class)
                        .block();
        return Optional.ofNullable(response)
                .orElseThrow(() -> new RuntimeException("Failed to get embedding"));
    }




}
