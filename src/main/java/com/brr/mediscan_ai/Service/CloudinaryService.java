
package com.brr.mediscan_ai.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryService {

    private final Cloudinary cloudinary;

    // ==========================
    // Upload File
    // ==========================
    public Map<String, Object> uploadFile(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty.");
        }

        String contentType = file.getContentType();

        String folder;
        String resourceType;

        if (contentType != null && contentType.startsWith("image/")) {

            folder = "mediscan-ai/images";
            resourceType = "image";

        } else if ("application/pdf".equals(contentType)) {

            folder = "mediscan-ai/reports";
            resourceType = "raw";

        } else {

            throw new RuntimeException("Unsupported file type : " + contentType);
        }

        return cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap(
                        "folder", folder,
                        "resource_type", resourceType,
                        "use_filename", true,
                        "unique_filename", true,
                        "overwrite", false
                )
        );
    }

    // ==========================
    // Delete File
    // ==========================
    public Map<String, Object> deleteFile(String publicId, String resourceType) throws IOException {

        Map<String, Object> result = cloudinary.uploader().destroy(
                publicId,
                ObjectUtils.asMap(
                        "resource_type", resourceType,
                        "invalidate", true
                )
        );

        System.out.println("Cloudinary Delete Response : " + result);

        return result;
    }

    // ==========================
    // Generate File URL
    // ==========================
    public String getFileUrl(String publicId, String resourceType) {

        return cloudinary.url()
                .resourceType(resourceType)
                .secure(true)
                .generate(publicId);
    }
}