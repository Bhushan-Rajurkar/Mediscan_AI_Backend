package com.brr.mediscan_ai.Service;


import com.brr.mediscan_ai.Entity.ProfileEntity;
import com.brr.mediscan_ai.Repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {
    private  final ProfileRepository profileRepository;
    //this methode is responsible for loading user from database based on email
    //And returning user details to spring security
    @Override
    public UserDetails loadUserByUsername(String email)  throws UsernameNotFoundException {
        ProfileEntity existingProfile= profileRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        return User.builder()
                .username(existingProfile.getEmail())
                .password(existingProfile.getPassword())
                .authorities(Collections.emptyList())
                .build();
    }
}
