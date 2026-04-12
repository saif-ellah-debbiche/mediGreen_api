package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port;

import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.ImageRecongnition.PlantPrediction;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PlantRecognitionService {
    List<PlantPrediction> classifyPlant(MultipartFile image, String lang) throws Exception;
}
