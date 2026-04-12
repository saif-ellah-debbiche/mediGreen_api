package org.saifdebbiche.medigreen.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "app")
public class AppConfig {

    private List<LanguageConfig> supportedLanguages;

    public List<LanguageConfig> getSupportedLanguages() {
        return supportedLanguages;
    }

    public void setSupportedLanguages(List<LanguageConfig> supportedLanguages) {
        this.supportedLanguages = supportedLanguages;
    }
}
