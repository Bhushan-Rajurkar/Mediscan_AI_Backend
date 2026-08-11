package com.brr.mediscan_ai.Service;

import com.brr.mediscan_ai.Entity.FcmTokenEntity;
import com.brr.mediscan_ai.Entity.ProfileEntity;
import com.brr.mediscan_ai.Repository.FcmTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FcmTokenServiceImpl implements FcmTokenService {

    private final FcmTokenRepository fcmTokenRepository;
    private final ProfileService profileService;

    @Override
    public FcmTokenEntity registerToken(FcmTokenEntity token) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        return fcmTokenRepository
                .findByDeviceIdAndUser(token.getDeviceId(), currentUser)
                .map(existing -> {

                    existing.setFcmToken(token.getFcmToken());
                    existing.setDeviceType(token.getDeviceType());
                    existing.setActive(true);

                    return fcmTokenRepository.save(existing);

                }).orElseGet(() -> {

                    token.setUser(currentUser);
                    token.setActive(true);

                    return fcmTokenRepository.save(token);

                });
    }

    @Override
    public FcmTokenEntity updateToken(Long id, FcmTokenEntity token) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        FcmTokenEntity existing = fcmTokenRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new RuntimeException("Device not found"));

        existing.setFcmToken(token.getFcmToken());
        existing.setDeviceType(token.getDeviceType());

        return fcmTokenRepository.save(existing);
    }

    @Override
    public List<FcmTokenEntity> getMyDevices() {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        return fcmTokenRepository.findByUser(currentUser);
    }

    @Override
    public FcmTokenEntity activateToken(Long id) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        FcmTokenEntity token = fcmTokenRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new RuntimeException("Device not found"));

        token.setActive(true);

        return fcmTokenRepository.save(token);
    }

    @Override
    public FcmTokenEntity deactivateToken(Long id) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        FcmTokenEntity token = fcmTokenRepository
                .findByIdAndUserAndActiveTrue(id, currentUser)
                .orElseThrow(() ->
                        new RuntimeException("Device not found"));

        token.setActive(false);

        return fcmTokenRepository.save(token);
    }

    @Override
    public void unregisterToken(Long id) {

        ProfileEntity currentUser = profileService.getCurrentProfile();

        FcmTokenEntity token = fcmTokenRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new RuntimeException("Device not found"));

        fcmTokenRepository.delete(token);
    }
}