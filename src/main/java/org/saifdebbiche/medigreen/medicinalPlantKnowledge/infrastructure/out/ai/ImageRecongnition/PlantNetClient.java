package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.ImageRecongnition;

import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.PlantRecognitionService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.Duration;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlantNetClient implements PlantRecognitionService {
    @Value("${plantnet.api.key}")
    private String apiKey;
    private static final String PLANTNET_URL = "https://my-api.plantnet.org/v2/identify/all";

    private final WebClient webClient;

    public List<PlantPrediction> classifyPlant(MultipartFile image, String lang) throws Exception {

        String originalFilename = image.getOriginalFilename() != null
                ? image.getOriginalFilename().toLowerCase()
                : "image.jpg";

        MediaType mediaType;
        if (originalFilename.endsWith(".png"))       mediaType = MediaType.IMAGE_PNG;
        else if (originalFilename.endsWith(".gif"))  mediaType = MediaType.IMAGE_GIF;
        else if (originalFilename.endsWith(".webp")) mediaType = MediaType.parseMediaType("image/webp");
        else                                         mediaType = MediaType.IMAGE_JPEG;

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("images", new HttpEntity<>(
                new ByteArrayResource(image.getBytes()) {
                    @Override
                    public String getFilename() { return originalFilename; }
                },
                new HttpHeaders() {{ setContentType(mediaType); }}
        ));
        body.add("organs", "auto");

        // ✅ lang param controls language of commonNames in response
        String url = PLANTNET_URL
                + "?api-key=" + apiKey
                + "&lang=" + (lang != null ? lang : "en")
                + "&include-related-images=true";

        WebClient webClient = WebClient.builder()
                .codecs(c -> c.defaultCodecs().maxInMemorySize(10 * 1024 * 1024))
                .build();

        Map response = webClient.post()
                .uri(url)
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .timeout(Duration.ofSeconds(30))
                .block();

        // ✅ print remaining requests so you track your daily limit
        System.out.println("🌿 Remaining PlantNet requests today: "
                + response.get("remainingIdentificationRequests"));

        List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");

        return results.stream()
                .limit(3)
                .map(r -> {
                    Map<String, Object> species = (Map<String, Object>) r.get("species");

                    double score = (Double) r.get("score");

                    String scientificName     = (String) species.get("scientificNameWithoutAuthor");
                    String scientificNameFull = (String) species.get("scientificName");

                    List<String> commonNames  = (List<String>) species.getOrDefault("commonNames", List.of());

                    Map<String, Object> genus  = (Map<String, Object>) species.get("genus");
                    Map<String, Object> family = (Map<String, Object>) species.get("family");
                    String genusName  = genus  != null ? (String) genus.get("scientificNameWithoutAuthor")  : null;
                    String familyName = family != null ? (String) family.get("scientificNameWithoutAuthor") : null;

                    Map<String, Object> gbif = (Map<String, Object>) r.get("gbif");
                    String gbifId = gbif != null ? (String) gbif.get("id") : null;

                    // ✅ extract image URL
                    String imageUrl = null;
                    List<Map<String, Object>> images = (List<Map<String, Object>>) r.get("images");
                    if (images != null && !images.isEmpty()) {
                        Map<String, Object> urls = (Map<String, Object>) images.get(0).get("url");
                        if (urls != null) imageUrl = (String) urls.get("m");
                    }

                    // ✅ print each result clearly
                    System.out.println("-----------------------------");
                    System.out.println("🌱 Scientific : " + scientificNameFull);
                    System.out.println("📛 Common     : " + commonNames);
                    System.out.println("🌿 Genus      : " + genusName);
                    System.out.println("🏷️  Family     : " + familyName);
                    System.out.printf( "📊 Score      : %.2f%%%n", score * 100);
                    System.out.println("🔗 GBIF ID    : " + gbifId);
                    System.out.println("🖼️  Image URL  : " + imageUrl);
                    double mountedScore =Math.round(((Double) r.get("score")) * 100 * 100.0) / 100.0;
                    return PlantPrediction.builder()
                            .score((float)mountedScore)
                            .scientificName(scientificName)
                            .gbifId(gbifId)
                            .family(familyName)
                            .genus(genusName)
                            .scientificNameFull(scientificNameFull)
                            .commonNames(commonNames)
                            .imageUrl(imageUrl)
                            .build();

                })
                .collect(Collectors.toList());
    }

    private byte[] resizeImage(byte[] originalBytes, int width, int height) throws Exception {
        BufferedImage original = ImageIO.read(new ByteArrayInputStream(originalBytes));
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = resized.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(original, 0, 0, width, height, null);
        g.dispose();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(resized, "JPEG", out);
        return out.toByteArray();
    }
}
