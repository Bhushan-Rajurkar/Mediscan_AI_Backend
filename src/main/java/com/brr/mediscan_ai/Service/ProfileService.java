package com.brr.mediscan_ai.Service;


import com.brr.mediscan_ai.Dto.AuthDto;
import com.brr.mediscan_ai.Dto.ProfileDto;
import com.brr.mediscan_ai.Entity.ProfileEntity;
import com.brr.mediscan_ai.Repository.ProfileRepository;
import com.brr.mediscan_ai.Util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Value("${app.activation.url}")
    private String activationURL;

    // ===========================
    // Register
    // ===========================
    public ProfileDto registerProfile(ProfileDto profileDto) {

        ProfileEntity newProfile = toEntity(profileDto);

        newProfile.setActivationToken(UUID.randomUUID().toString());

        newProfile = profileRepository.save(newProfile);

        String activationLink =
                activationURL + "/api/v1/activate?token=" +
                        newProfile.getActivationToken();

        String subject = "Activate your MediScan AI Account";

        String body =
                "Click on the link below to activate your account:\n\n"
                        + activationLink;

        emailService.sendEmail(
                newProfile.getEmail(),
                subject,
                body
        );

        return toDTO(newProfile);
    }

    // ===========================
    // Entity -> DTO
    // ===========================
    public ProfileDto toDTO(ProfileEntity profileEntity) {

        return ProfileDto.builder()
                .id(profileEntity.getId())
                .fullName(profileEntity.getFullName())
                .email(profileEntity.getEmail())
                .profileImageUrl(profileEntity.getProfileImageUrl())
                .createdAt(profileEntity.getCreatedAt())
                .updatedAt(profileEntity.getUpdatedAt())
                .build();
    }

    // ===========================
    // DTO -> Entity
    // ===========================
    public ProfileEntity toEntity(ProfileDto profileDto) {

        return ProfileEntity.builder()
                .id(profileDto.getId())
                .fullName(profileDto.getFullName())
                .email(profileDto.getEmail())
                .password(passwordEncoder.encode(profileDto.getPassword()))
                .profileImageUrl(profileDto.getProfileImageUrl())
                .createdAt(profileDto.getCreatedAt())
                .updatedAt(profileDto.getUpdatedAt())
                .build();
    }

    // ===========================
    // Activate Account
    // ===========================
    public boolean activateProfile(String token) {

        return profileRepository.findByActivationToken(token)
                .map(profile -> {

                    profile.setIsActive(true);

                    profileRepository.save(profile);

                    return true;

                }).orElse(false);
    }

    // ===========================
    // Check Active
    // ===========================
    public Boolean isAccountActive(String email) {

        return profileRepository.findByEmail(email)
                .map(ProfileEntity::getIsActive)
                .orElse(false);
    }

    // ===========================
    // Logged-in User
    // ===========================
    public ProfileEntity getCurrentProfile() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        System.out.println(authentication);
        System.out.println(authentication.getName());

        return profileRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with email : "
                                        + authentication.getName()));
    }

    // ===========================
    // Public Profile
    // ===========================
    public ProfileDto getPublicProfile(String email) {

        ProfileEntity currentUser;

        if (email == null) {

            currentUser = getCurrentProfile();

        } else {

            currentUser = profileRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new UsernameNotFoundException(
                                    "User not found with email : "
                                            + email));
        }

        return toDTO(currentUser);
    }

    // ===========================
    // Login
    // ===========================
    public Map<String, Object> authenticateAndGenerateToken(AuthDto authDto) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authDto.getEmail(),
                            authDto.getPassword()
                    )
            );

            String token = jwtUtil.generateToken(authDto.getEmail());

            return Map.of(
                    "token", token,
                    "user", getPublicProfile(authDto.getEmail())
            );

        } catch (Exception e) {

            throw new RuntimeException("Invalid email or password");
        }
    }

    // ===========================
    // Save FCM Token
    // ===========================
    public void saveFcmToken(String fcmToken) {

        ProfileEntity profile = getCurrentProfile();

        profile.setFcmToken(fcmToken);

        profileRepository.save(profile);
    }


    //Forgot Password code
    // ===========================
    // Forgot Password Request
    // ===========================
    public String generatePasswordResetToken(String email) {
        ProfileEntity profile = profileRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email : " + email));

        // Generate a unique reset token
        String resetToken = UUID.randomUUID().toString();
        profile.setResetToken(resetToken);

        // Save the updated profile with the token
        profileRepository.save(profile);

        // Construct the reset link (adjust the endpoint path to match your frontend/controller)
        String resetLink = activationURL + "/api/v1/reset-password?token=" + resetToken;
        String subject = "Reset your MediScan AI Password";
        String body = "You requested a password reset. Click on the link below to set a new password:\n\n"
                + resetLink + "\n\nIf you did not request this, please ignore this email.";

        // Send the email
        emailService.sendEmail(profile.getEmail(), subject, body);

        return "Password reset link sent successfully.";
    }

    // ===========================
    // Reset Password Execution
    // ===========================
    public boolean resetPassword(String token, String newPassword) {
        return profileRepository.findByResetToken(token)
                .map(profile -> {
                    // Update password and encode it
                    profile.setPassword(passwordEncoder.encode(newPassword));

                    // Invalidate the token so it can't be reused
                    profile.setResetToken(null);

                    profileRepository.save(profile);
                    return true;
                })
                .orElseThrow(() -> new RuntimeException("Invalid or expired password reset token."));
    }
}