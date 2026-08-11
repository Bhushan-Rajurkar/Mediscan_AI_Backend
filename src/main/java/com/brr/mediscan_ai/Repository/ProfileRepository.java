package com.brr.mediscan_ai.Repository;

import com.brr.mediscan_ai.Entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity,Long> {

    // select * from tbl_profiles where email = ?
    Optional<ProfileEntity> findByEmail (String email);
    // select * from tbl_profiles where activation_token = ?
    Optional<ProfileEntity> findByActivationToken(String activationToken);
    Optional<ProfileEntity> findByResetToken(String resetToken);
}

