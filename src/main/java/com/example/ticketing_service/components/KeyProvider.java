package com.example.ticketing_service.components;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

public class KeyProvider {

    @Value("${security.secret.key}")
    private String keyString;

    public String getKeyString() {
        return keyString;
    }
}
