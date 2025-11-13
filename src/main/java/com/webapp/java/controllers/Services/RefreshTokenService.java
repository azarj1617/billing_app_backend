package com.webapp.java.controllers.Services;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class RefreshTokenService {

    // In-memory store (for demo / dev)
    private final Map<String, String> refreshTokens = new ConcurrentHashMap<>();

    // Generate and store refresh token for a username
    public String createRefreshToken(String username) {
        String refreshToken = UUID.randomUUID().toString();
        refreshTokens.put(refreshToken, username);
        return refreshToken;
    }

    // Validate token exists
    public boolean isValid(String token) {
        return refreshTokens.containsKey(token);
    }

    // Get username from refresh token
    public String getUsername(String token) {
        return refreshTokens.get(token);
    }

    // Revoke token (e.g., on logout)
    public void revokeToken(String token) {
        refreshTokens.remove(token);
    }
}
