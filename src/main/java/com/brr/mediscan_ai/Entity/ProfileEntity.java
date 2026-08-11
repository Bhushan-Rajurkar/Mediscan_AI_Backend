//package com.brr.mediscan_ai.Entity;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.PrePersist;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name="tbl_profiles")
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class ProfileEntity {
//    @jakarta.persistence.Id
//    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
//    private Long id;
//    private String fullName;
//    @Column(unique=true)
//    private String email;
//    private String password;
//    private String profileImageUrl;
//    @Column(updatable = false)
//    @CreationTimestamp
//    private LocalDateTime createdAt;
//    @UpdateTimestamp
//    private LocalDateTime updatedAt;
//
//    private Boolean isActive;
//    private String activationToken;
//
//    @Column(name = "reset_token")
//    private String resetToken;
//
//    @Column(length = 500)
//    private String fcmToken;
//
//    //before the entity is persisted
//    @PrePersist
//    public void prePersist(){
//        if(this.isActive==null){
//            isActive=false;
//
//        }
//    }
//
//
//}


package com.brr.mediscan_ai.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="tbl_profiles")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String password;

    private String profileImageUrl;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Boolean isActive;

    private String activationToken;

    @Column(name = "reset_token")
    private String resetToken;

    @Column(length = 500)
    private String fcmToken;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<FileEntity> files = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.isActive == null) {
            isActive = false;
        }
    }


    //fcm entity
    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<FcmTokenEntity> fcmTokens = new ArrayList<>();
}