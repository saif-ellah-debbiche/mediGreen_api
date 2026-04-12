package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port;

import org.springframework.web.multipart.MultipartFile;

public interface ImageStorageService {
    String upload(MultipartFile file);
    String update(String imageUrl, MultipartFile file);
    void delete(String imageUrl);
}
