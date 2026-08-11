package com.brr.mediscan_ai.Repository;

import com.brr.mediscan_ai.Entity.FileEntity;
import com.brr.mediscan_ai.Entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface FileRepository extends JpaRepository<FileEntity, Long> {


        List<FileEntity> findByUser(ProfileEntity user);

        Optional<FileEntity> findByIdAndUser(Long id, ProfileEntity user);

//        List<FileEntity> findByUserAndFileNameContainingIgnoreCase(
//                ProfileEntity user,
//                String keyword
//        );

    List<FileEntity> findByFileNameContainingIgnoreCaseAndUser(
            String fileName,
            ProfileEntity user
    );



}