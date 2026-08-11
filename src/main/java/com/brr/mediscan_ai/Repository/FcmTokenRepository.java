//package com.brr.mediscan_ai.Repository;
//
//import com.brr.mediscan_ai.Entity.FcmTokenEntity;
//import com.brr.mediscan_ai.Entity.ProfileEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//@Repository
//public interface FcmTokenRepository extends JpaRepository<FcmTokenEntity, Long> {
//
//    Optional<FcmTokenEntity> findByFcmToken(String fcmToken);
//
//    List<FcmTokenEntity> findByUserIdAndActiveTrue(Long userId);
//
//    boolean existsByFcmToken(String fcmToken);
//
//
////    List<FcmTokenEntity> findByUserAndActiveTrue(ProfileEntity user);
//
//    void deleteByFcmToken(String fcmToken);
//}

package com.brr.mediscan_ai.Repository;

import com.brr.mediscan_ai.Entity.FcmTokenEntity;
import com.brr.mediscan_ai.Entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface FcmTokenRepository extends JpaRepository<FcmTokenEntity, Long> {

    // Register & Update Token
    Optional<FcmTokenEntity> findByDeviceIdAndUser(
            String deviceId,
            ProfileEntity user
    );

    // Get all devices of current user
    List<FcmTokenEntity> findByUser(ProfileEntity user);

    // Scheduler
    List<FcmTokenEntity> findByUserIdAndActiveTrue(Long userId);

    // Activate
    Optional<FcmTokenEntity> findByIdAndUser(
            Long id,
            ProfileEntity user
    );

    // Deactivate
    Optional<FcmTokenEntity> findByIdAndUserAndActiveTrue(
            Long id,
            ProfileEntity user
    );

//    // Prevent duplicate device registration (optional)
//    boolean existsByDeviceIdAndUser(
//            String deviceId,
//            ProfileEntity user
//    );
}