package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.cloudinary;


import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class CloudinaryConfig {
    @Value("${CLOUDINARY_URL}")
    private String coudinaryUrl;
    @Bean
    public Cloudinary  cloudinary() {
        return new Cloudinary(coudinaryUrl);
    }
}
