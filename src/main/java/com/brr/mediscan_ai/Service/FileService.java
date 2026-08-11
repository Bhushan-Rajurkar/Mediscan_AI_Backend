//package com.brr.mediscan_ai.Service;
//
//import com.brr.mediscan_ai.Dto.FileResponse;
//import com.brr.mediscan_ai.Entity.FileEntity;
//import com.brr.mediscan_ai.Entity.ProfileEntity;
//import com.brr.mediscan_ai.Repository.FileRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class FileService {
//
//    private final FileRepository fileRepository;
//    private final ProfileService profileService;
//    private final CloudinaryService cloudinaryService;
//
//    private static final List<String> ALLOWED_TYPES = List.of(
//            "application/pdf",
//            "image/jpeg",
//            "image/jpg",
//            "image/png",
//            "image/webp"
//    );
//
//    // ==========================
//    // Upload File
//    // ==========================
//    public FileResponse uploadFile(MultipartFile file) throws Exception {
//
//        if (file == null || file.isEmpty()) {
//            throw new RuntimeException("Please select a file.");
//        }
//
//        if (!ALLOWED_TYPES.contains(file.getContentType())) {
//            throw new RuntimeException("Only PDF, JPG, JPEG, PNG and WEBP files are allowed.");
//        }
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//
//        Map<?, ?> uploadResult = cloudinaryService.uploadFile(file);
//
//        FileEntity entity = new FileEntity();
//
//        entity.setFileName(file.getOriginalFilename());
//        entity.setFileType(file.getContentType());
//        entity.setCloudinaryUrl(uploadResult.get("secure_url").toString());
//        entity.setResourceType(uploadResult.get("resource_type").toString());
//        entity.setPublicId(uploadResult.get("public_id").toString());
//        entity.setSize(file.getSize());
//        entity.setUploadedAt(LocalDateTime.now());
//        entity.setUser(currentUser);
//
//        FileEntity savedFile = fileRepository.save(entity);
//
//        return convert(savedFile);
//    }
//
//    // ==========================
//    // List My Files
//    // ==========================
//    public List<FileResponse> getMyFiles() {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        return fileRepository.findByUser(currentUser)
//                .stream()
//                .map(this::convert)
//                .collect(Collectors.toList());
//    }
//
//    // ==========================
//    // Search Files
//    // ==========================
//    public List<FileResponse> searchFiles(String keyword) {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        return fileRepository
//                .findByUserAndFileNameContainingIgnoreCase(currentUser, keyword)
//                .stream()
//                .map(this::convert)
//                .collect(Collectors.toList());
//    }
//
//    // ==========================
//    // Get File By Id
//    // ==========================
//    public FileResponse getFile(Long id) {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        FileEntity file = fileRepository
//                .findByIdAndUser(id, currentUser)
//                .orElseThrow(() -> new RuntimeException("File not found."));
//
//        return convert(file);
//    }
//
//    // ==========================
//    // Delete File
//    // ==========================
////    public String deleteFile(Long id) throws Exception {
////
////        ProfileEntity currentUser = profileService.getCurrentProfile();
////
////        FileEntity file = fileRepository
////                .findByIdAndUser(id, currentUser)
////                .orElseThrow(() -> new RuntimeException("File not found."));
////
////        // Delete from Cloudinary
////        cloudinaryService.deleteFile(
////                file.getPublicId(),
////                file.getResourceType()
////        );
////
////        // Delete metadata from database
////        fileRepository.delete(file);
////
////        return "File deleted successfully.";
////    }
//    public String deleteFile(Long id) throws Exception {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        FileEntity file = fileRepository
//                .findByIdAndUser(id, currentUser)
//                .orElseThrow(() -> new RuntimeException("File not found."));
//
//        System.out.println("Deleting File ID: " + file.getId());
//        System.out.println("Public ID: " + file.getPublicId());
//        System.out.println("Resource Type: " + file.getResourceType());
//
//
//        cloudinaryService.deleteFile(
//                file.getPublicId(),
//                file.getResourceType()
//        );
//
//
//        fileRepository.delete(file);
//
//        return "File deleted successfully.";
//    }
//
//    // ==========================
//    // Entity -> DTO
//    // ==========================
//    private FileResponse convert(FileEntity file) {
//
//        FileResponse response = new FileResponse();
//
//        response.setId(file.getId());
//        response.setFileName(file.getFileName());
//        response.setFileType(file.getFileType());
//        response.setUrl(file.getCloudinaryUrl());
//        response.setSize(file.getSize());
//        response.setUploadedAt(file.getUploadedAt());
//
//        return response;
//    }
//
//
//
//    public FileEntity downloadFile(Long id) {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        return fileRepository
//                .findByIdAndUser(id, currentUser)
//                .orElseThrow(() ->
//                        new RuntimeException("File not found."));
//    }
//}


package com.brr.mediscan_ai.Service;

import com.brr.mediscan_ai.Dto.FileResponse;
import com.brr.mediscan_ai.Entity.FileEntity;
import com.brr.mediscan_ai.Entity.ProfileEntity;
import com.brr.mediscan_ai.Repository.FileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;
    private final ProfileService profileService;
    private final CloudinaryService cloudinaryService;

    private static final List<String> ALLOWED_TYPES = List.of(
            "application/pdf",
            "image/jpeg",
            "image/jpg",
            "image/png",
            "image/webp"
    );

    // ==========================
    // Upload File
    // ==========================
    public FileResponse uploadFile(MultipartFile file, String fileName) throws Exception {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Please select a file.");
        }

        if (fileName == null || fileName.trim().isEmpty()) {
            throw new RuntimeException("Please enter a file name.");
        }

        if (!ALLOWED_TYPES.contains(file.getContentType())) {
            throw new RuntimeException("Only PDF, JPG, JPEG, PNG and WEBP files are allowed.");
        }

        ProfileEntity currentUser = profileService.getCurrentProfile();

        Map<?, ?> uploadResult = cloudinaryService.uploadFile(file);

        FileEntity entity = new FileEntity();

        // User-defined name
        entity.setFileName(fileName.trim());

        // Original uploaded filename
        entity.setOriginalFileName(file.getOriginalFilename());

        entity.setFileType(file.getContentType());
        entity.setCloudinaryUrl(uploadResult.get("secure_url").toString());
        entity.setResourceType(uploadResult.get("resource_type").toString());
        entity.setPublicId(uploadResult.get("public_id").toString());
        entity.setSize(file.getSize());
        entity.setUploadedAt(LocalDateTime.now());
        entity.setUser(currentUser);

        FileEntity savedFile = fileRepository.save(entity);

        return convert(savedFile);
    }


    // ==========================
    // List Logged-in User Files
    // ==========================
    public List<FileResponse> getMyFiles() {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        return fileRepository.findByUser(currentUser)
                .stream()
                .map(this::convert)
                .collect(Collectors.toList());
    }

    // ==========================
    // Search Files
    // ==========================
//    public List<FileResponse> searchFiles(String keyword) {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        return fileRepository
//                .findByUserAndFileNameContainingIgnoreCase(currentUser, keyword)
//                .stream()
//                .map(this::convert)
//                .collect(Collectors.toList());
//    }
    public List<FileResponse> searchFiles(String keyword) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        List<FileEntity> files = fileRepository
                .findByFileNameContainingIgnoreCaseAndUser(
                        keyword,
                        currentUser
                );

        return files.stream()
                .map(this::convert)
                .collect(Collectors.toList());
    }

    // ==========================
    // Get File By Id
    // ==========================
    public FileResponse getFile(Long id) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        FileEntity file = fileRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new RuntimeException("File not found."));

        return convert(file);
    }

    // ==========================
    // Delete File
    // ==========================
    public String deleteFile(Long id) throws Exception {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        FileEntity file = fileRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new RuntimeException("File not found."));

        System.out.println("Deleting File ID: " + file.getId());
        System.out.println("Public ID: " + file.getPublicId());
        System.out.println("Resource Type: " + file.getResourceType());

        cloudinaryService.deleteFile(
                file.getPublicId(),
                file.getResourceType()
        );

        fileRepository.delete(file);

        return "File deleted successfully.";
    }

    // ==========================
    // Download File
    // ==========================
    public FileEntity downloadFile(Long id) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        return fileRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new RuntimeException("File not found."));
    }

    // ==========================
    // Entity -> DTO
    // ==========================
    private FileResponse convert(FileEntity file) {

        return FileResponse.builder()
                .id(file.getId())
                .fileName(file.getFileName())
                .originalFileName(file.getOriginalFileName())
                .fileType(file.getFileType())
                .resourceType(file.getResourceType())
                .publicId(file.getPublicId())
                .url(file.getCloudinaryUrl())
                .size(file.getSize())
                .uploadedAt(file.getUploadedAt())
                .build();
    }
}