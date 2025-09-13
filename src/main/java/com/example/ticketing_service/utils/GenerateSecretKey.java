package com.example.ticketing_service.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;

@Component
public class GenerateSecretKey {

    private final String keyString;

    public GenerateSecretKey(@Value("${security.secret.key}") String keyString) {
        this.keyString = keyString;
    }

    public SecretKey generateSecretKey() {
        // Convert string to bytes

        byte[] keyBytes = keyString.getBytes(StandardCharsets.UTF_8);

        // For AES, the key must be 16, 24, or 32 bytes (128, 192, 256 bit)
        keyBytes = Arrays.copyOf(keyBytes, 32); // pad or trim to 32 bytes (AES-256)

        // Create SecretKeySpec
        return new SecretKeySpec(keyBytes, "AES");
    }


    public static GCMParameterSpec generateIv() {
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);
        return new GCMParameterSpec(128, iv);
    }
    
}
