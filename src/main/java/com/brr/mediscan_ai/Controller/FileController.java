//package com.brr.mediscan_ai.Controller;
//
//import com.brr.mediscan_ai.Dto.FileResponse;
//import com.brr.mediscan_ai.Entity.FileEntity;
//import com.brr.mediscan_ai.Entity.ProfileEntity;
//import com.brr.mediscan_ai.Service.FileService;
//import com.brr.mediscan_ai.Service.ProfileService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.UrlResource;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.nio.file.Path;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/v1/files")
//@CrossOrigin
//@RequiredArgsConstructor
//public class FileController {
//
//    private final FileService fileService;
//    private final com.brr.mediscan_ai.Repository.FileRepository fileRepository;
//    private final ProfileService profileService;
//
//    // ==========================
//    // Upload File
//    // ==========================
////    @PostMapping("/upload")
////    public ResponseEntity<String> uploadFile(
////            @RequestParam("file") MultipartFile file) {
////
////        try {
////            String response = fileService.saveFile(file);
////            return ResponseEntity.ok(response);
////
////        } catch (Exception e) {
////            return ResponseEntity.badRequest()
////                    .body("File upload failed : " + e.getMessage());
////        }
////    }
//
//    @PostMapping("/upload")
//    public ResponseEntity<?> uploadFile(
//            @RequestParam("file") MultipartFile file) {
//
//        try {
//
//            return ResponseEntity.ok(fileService.uploadFile(file));
//
//        } catch (RuntimeException e) {
//
//            return ResponseEntity.badRequest().body(
//                    Map.of(
//                            "success", false,
//                            "message", e.getMessage()
//                    )
//            );
//
//        } catch (Exception e) {
//
//            return ResponseEntity.internalServerError().body(
//                    Map.of(
//                            "success", false,
//                            "message", "File upload failed",
//                            "error", e.getMessage()
//                    )
//            );
//        }
//    }
//
////   // Or, if you want to return a structured JSON response:
////@PostMapping("/upload")
////public ResponseEntity<?> uploadFile(
////        @RequestParam("file") MultipartFile file) {
////
////    try {
////
////        return ResponseEntity.ok(fileService.uploadFile(file));
////
////    } catch (RuntimeException e) {
////
////        return ResponseEntity.badRequest().body(
////                Map.of(
////                        "success", false,
////                        "message", e.getMessage()
////                )
////        );
////
////    } catch (Exception e) {
////
////        return ResponseEntity.internalServerError().body(
////                Map.of(
////                        "success", false,
////                        "message", "File upload failed",
////                        "error", e.getMessage()
////                )
////        );
////    }
////}
//    // ==========================
//    // Download File
//    // ==========================
//    @GetMapping("/download/{id}")
//    public ResponseEntity<Resource> downloadFile(@PathVariable Long id) {
//
//        try {
//
//            FileEntity file = fileService.getFileById(id);
//
//            Path path = fileService.getFilePath(id);
//
//            Resource resource = new UrlResource(path.toUri());
//
//            if (!resource.exists() || !resource.isReadable()) {
//                return ResponseEntity.notFound().build();
//            }
//
//            return ResponseEntity.ok()
//                    .header(HttpHeaders.CONTENT_DISPOSITION,
//                            "attachment; filename=\"" + file.getName() + "\"")
//                    .body(resource);
//
//        } catch (Exception e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    // ==========================
//    // List Files
//    // ==========================
////    @GetMapping("/list")
////    public ResponseEntity<List<FileEntity>> listFiles(
////            @RequestParam(value = "parentFolderId", required = false) Long parentFolderId) {
////
////        return ResponseEntity.ok(
////                fileService.getFilesInFolder(parentFolderId)
////        );
////    }
//
//
//    public List<FileEntity> getAllFilesByUser() {
//
//        ProfileEntity currentUser = profileService.getCurrentProfile();
//
//        return fileRepository.findByUser(currentUser);
//    }
//    // ==========================
//    // Get Single File Metadata
//    // ==========================
//    @GetMapping("/{id}")
//    public ResponseEntity<FileEntity> getFile(@PathVariable Long id) {
//
//        try {
//            return ResponseEntity.ok(fileService.getFileById(id));
//
//        } catch (Exception e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    // ==========================
//    // Delete File
//    // ==========================
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<String> deleteFile(@PathVariable Long id) {
//
//        try {
//
//            fileService.deleteById(id);
//
//            return ResponseEntity.ok("File deleted successfully.");
//
//        } catch (Exception e) {
//
//            return ResponseEntity.status(404)
//                    .body(e.getMessage());
//        }
//    }
//}
//



package com.brr.mediscan_ai.Controller;

import com.brr.mediscan_ai.Dto.FileResponse;
import com.brr.mediscan_ai.Entity.FileEntity;
import com.brr.mediscan_ai.Service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FileController {

    private final FileService fileService;

    // ==========================
    // Upload File
    // ==========================
//    @PostMapping("/upload")
//    public ResponseEntity<?> uploadFile(
//            @RequestParam("file") MultipartFile file) {
//        System.out.println("UPLOAD API HIT");
//
//        try {
//
//            return ResponseEntity.ok(fileService.uploadFile(file));
//
//        } catch (RuntimeException e) {
//
//            return ResponseEntity.badRequest().body(
//                    Map.of(
//                            "success", false,
//                            "message", e.getMessage()
//                    )
//            );
//
//        } catch (Exception e) {
//
//            return ResponseEntity.internalServerError().body(
//                    Map.of(
//                            "success", false,
//                            "message", "File upload failed.",
//                            "error", e.getMessage()
//                    )
//            );
//        }
//    }

    //// heree the changes for namegiving tofile
    ///
//    @PostMapping("/upload")
//    public ResponseEntity<?> uploadFile(
//            @RequestParam("file") MultipartFile file) {
//
//        try {
//
//            System.out.println("UPLOAD CONTROLLER HIT");
//
//            return ResponseEntity.ok(fileService.uploadFile(file));
//
//        } catch (Exception e) {
//
//            e.printStackTrace();
//
//            return ResponseEntity.internalServerError()
//                    .body(e.getMessage());
//        }
//    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("fileName") String fileName) {

        try {

            System.out.println("UPLOAD CONTROLLER HIT");

            return ResponseEntity.ok(
                    fileService.uploadFile(file, fileName)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    Map.of(
                            "success", false,
                            "message", e.getMessage()
                    )
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().body(
                    Map.of(
                            "success", false,
                            "message", "File upload failed.",
                            "error", e.getMessage()
                    )
            );
        }
    }


    // ==========================
    // List Logged-in User Files
    // ==========================
    @GetMapping
    public ResponseEntity<?> getMyFiles() {

        try {

            List<FileResponse> files = fileService.getMyFiles();

            return ResponseEntity.ok(files);

        } catch (Exception e) {

            return ResponseEntity.internalServerError().body(
                    e.getMessage()
            );
        }
    }

    // ==========================
    // Get Single File
    // ==========================
    @GetMapping("/{id}")
    public ResponseEntity<?> getFile(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(fileService.getFile(id));

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    e.getMessage()
            );
        }
    }

    // ==========================
    // Search Files
    // ==========================
//    @GetMapping("/search")
//    public ResponseEntity<?> searchFiles(
//            @RequestParam String keyword) {
//
//        try {
//
//            return ResponseEntity.ok(
//                    fileService.searchFiles(keyword)
//            );
//
//        } catch (Exception e) {
//
//            return ResponseEntity.internalServerError().body(
//                    e.getMessage()
//            );
//        }
//    }


    @GetMapping("/search")
    public ResponseEntity<?> searchFiles(
            @RequestParam String keyword) {

        try {

            List<FileResponse> files = fileService.searchFiles(keyword);

            return ResponseEntity.ok(files);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }


    // ==========================
    // Delete File
    // ==========================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFile(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    fileService.deleteFile(id)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    e.getMessage()
            );

        } catch (Exception e) {

            return ResponseEntity.internalServerError().body(
                    e.getMessage()
            );
        }
    }


    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable Long id) {

        try {

            FileEntity file = fileService.downloadFile(id);

            Resource resource = new UrlResource(file.getCloudinaryUrl());

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + file.getFileName() + "\""
                    )
                    .body(resource);

        } catch (Exception e) {

            return ResponseEntity.notFound().build();
        }
    }
}