package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.embeding;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OpenAIEmbeddingService implements EmbeddingService{

    @Value("${huggingface.token}")
    private String hangingFaceToken;

    @Value("${huggingface.url}")
    private String hangingFaceUrl;

    private final WebClient webClient;

    @Override
    public Float[] getEmbedding(String text) {
        EmbedRequest request = new EmbedRequest(text);
        EmbedResponse response =
                webClient.post()
                        .uri(hangingFaceUrl)
                        .header("Authorization", "Bearer " + hangingFaceToken)
                        .bodyValue(request)
                        .retrieve()
                        .bodyToMono(EmbedResponse.class)
                        .block();
        return Optional.ofNullable(response)
                .map(EmbedResponse::getEmbedding)
                .map(arr -> {
                    Float[] boxed = new Float[arr.length];
                    for (int i = 0; i < arr.length; i++) {
                        boxed[i] = arr[i];
                    }
                    return boxed;
                })
                .orElseThrow(() -> new RuntimeException("Failed to get embedding"));
    }


}
