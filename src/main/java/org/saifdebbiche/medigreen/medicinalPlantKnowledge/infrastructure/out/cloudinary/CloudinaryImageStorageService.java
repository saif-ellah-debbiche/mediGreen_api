package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.cloudinary;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.port.ImageStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
@Service
public class CloudinaryImageStorageService implements ImageStorageService {
    private final Cloudinary cloudinary;

    public CloudinaryImageStorageService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }


    @Override
    public String upload(MultipartFile file) {

        try {

            Map<String, Object> options = Map.of(
                    "use_filename", true,
                    "unique_filename", true,
                    "overwrite", true
            );

            Map uploadResult = cloudinary.uploader()
                    .upload(file.getBytes(), options);

            return uploadResult.get("secure_url").toString();

        } catch (IOException e) {
            throw new RuntimeException("Upload failed", e);
        }
    }
    @Override
    public String update(String imageUrl, MultipartFile file) {

        try {
            String publicId = extractPublicId(imageUrl);
            Map<String, Object> options = Map.of(
                    "public_id", publicId,
                    "overwrite", true
            );

            Map uploadResult = cloudinary.uploader()
                    .upload(file.getBytes(), options);

            return uploadResult.get("secure_url").toString();

        } catch (IOException e) {
            throw new RuntimeException("Image update failed", e);
        }
    }

    @Override
    public void delete(String imageUrl) {

        try {
            String publicId = extractPublicId(imageUrl);
            Map result = cloudinary.uploader()
                    .destroy(publicId, ObjectUtils.emptyMap());

        } catch (Exception e) {
            throw new RuntimeException("Image deletion failed", e);
        }
    }

    public String extractPublicId(String imageUrl) {

        String[] parts = imageUrl.split("/upload/")[1].split("\\.");

        return parts[0];
    }
}
