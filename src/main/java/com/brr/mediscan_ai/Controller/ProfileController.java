package com.brr.mediscan_ai.Controller;




import com.brr.mediscan_ai.Dto.AuthDto;
import com.brr.mediscan_ai.Dto.ProfileDto;
import com.brr.mediscan_ai.Service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("/register")
    public ResponseEntity<ProfileDto> registerProfile(@RequestBody ProfileDto profileDto) {
        ProfileDto registerProfile = profileService.registerProfile(profileDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerProfile);

    }
    @GetMapping("/activate")
    public ResponseEntity<String> activateProfile(@RequestParam String token){
        boolean isActivated= profileService.activateProfile(token);
        if(isActivated){
            return ResponseEntity.ok("Profile Activated Successfully");//(new ProfileDto());
        }
        else{
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Activation Token not found or already used");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> login(@RequestBody AuthDto authDto){
        try{
            if(!profileService.isAccountActive(authDto.getEmail())){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message","Account is not activated"
                ));
            }
            Map<String, Object>response= profileService.authenticateAndGenerateToken(authDto);
            return ResponseEntity.ok(response);

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message",e.getMessage()));
        }

    }
    @GetMapping("/test")
    public String test(){
        return "test successful";
    }

    @GetMapping("/profile")
    public ResponseEntity<ProfileDto>  getPublicProfile(){
        ProfileDto profiledto=profileService.getPublicProfile(null);
        return ResponseEntity.ok(profiledto);
    }




    // ===========================
    // 1. Request Password Reset Link
    // ===========================
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> requestBody) {
        String email = requestBody.get("email");

        if (email == null || email.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
        }

        try {
            String message = profileService.generatePasswordResetToken(email);
            return ResponseEntity.ok(Map.of("message", message));
        } catch (UsernameNotFoundException e) {
            // Returns a 404 if the email isn't in the database
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Failed to send reset email"));
        }
    }

    // ===========================
    // 2. Execute Password Reset
    // ===========================
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestParam("token") String token,
            @RequestBody Map<String, String> requestBody) {

        String newPassword = requestBody.get("newPassword");

        if (newPassword == null || newPassword.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "New password is required"));
        }

        try {
            boolean isReset = profileService.resetPassword(token, newPassword);

            if (isReset) {
                return ResponseEntity.ok(Map.of("message", "Password has been reset successfully. You can now log in."));
            } else {
                return ResponseEntity.badRequest().body(Map.of("error", "Invalid or expired reset token."));
            }
        } catch (RuntimeException e) {
            // Catches the "Invalid or expired password reset token" exception from the service
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

}

//    @PostMapping("/fcm-token")
//    public ResponseEntity<String> saveFcmToken(
//            @RequestBody FcmTokenDto dto) {
//
//        profileService.saveFcmToken(dto.getFcmToken());
//
//        return ResponseEntity.ok("FCM Token Saved Successfully");
//    }

//FileInputStream serviceAccount =
//        new FileInputStream("path/to/serviceAccountKey.json");
//
//FirebaseOptions options = new FirebaseOptions.Builder()
//        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
//        .build();
//
//FirebaseApp.initializeApp(options);
