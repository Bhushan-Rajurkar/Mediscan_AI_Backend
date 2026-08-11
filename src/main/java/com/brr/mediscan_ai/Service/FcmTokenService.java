package com.brr.mediscan_ai.Service;

import com.brr.mediscan_ai.Entity.FcmTokenEntity;

import java.util.List;

public interface FcmTokenService {

    FcmTokenEntity registerToken(FcmTokenEntity token);

    FcmTokenEntity updateToken(Long id, FcmTokenEntity token);

    List<FcmTokenEntity> getMyDevices();

    FcmTokenEntity activateToken(Long id);

    FcmTokenEntity deactivateToken(Long id);

    void unregisterToken(Long id);
}