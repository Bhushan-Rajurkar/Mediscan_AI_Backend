package com.brr.mediscan_ai.Dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileDto {
    private Long id;
    private String fullName;
    private String email;
    private String profileImageUrl;
    private String password;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}

