package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.embeding;

public class EmbedRequest {
    private String text;

    public EmbedRequest(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
