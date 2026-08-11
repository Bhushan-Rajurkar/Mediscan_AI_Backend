package com.brr.mediscan_ai.Controller;

import com.brr.mediscan_ai.Entity.FcmTokenEntity;
import com.brr.mediscan_ai.Service.FcmTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fcm")
@RequiredArgsConstructor
@CrossOrigin("*")
public class FcmTokenController {

    private final FcmTokenService fcmTokenService;

    @PostMapping("/register")
    public ResponseEntity<FcmTokenEntity> register(
            @RequestBody FcmTokenEntity token) {

        return ResponseEntity.ok(
                fcmTokenService.registerToken(token));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<FcmTokenEntity> update(
            @PathVariable Long id,
            @RequestBody FcmTokenEntity token) {

        return ResponseEntity.ok(
                fcmTokenService.updateToken(id, token));
    }

    @GetMapping("/my-devices")
    public ResponseEntity<List<FcmTokenEntity>> getDevices() {

        return ResponseEntity.ok(
                fcmTokenService.getMyDevices());
    }

    @PatchMapping("/activate/{id}")
    public ResponseEntity<FcmTokenEntity> activate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                fcmTokenService.activateToken(id));
    }

    @PatchMapping("/deactivate/{id}")
    public ResponseEntity<FcmTokenEntity> deactivate(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                fcmTokenService.deactivateToken(id));
    }

    @DeleteMapping("/unregister/{id}")
    public ResponseEntity<String> unregister(
            @PathVariable Long id) {

        fcmTokenService.unregisterToken(id);

        return ResponseEntity.ok("Device unregistered successfully.");
    }
}