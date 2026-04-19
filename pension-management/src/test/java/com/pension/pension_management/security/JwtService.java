package com.pension.pension_management.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret:your-super-secret-key-2026-make-it-at-least-64-characters-long-for-hs512}")
    private String secretKey;

    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 24 hours

    private Key getSigningKey() {
        // Ensure the key is long enough for HS512 (recommended)
        byte[] keyBytes = secretKey.getBytes();
        if (keyBytes.length < 64) {
            throw new IllegalArgumentException("JWT secret key must be at least 64 characters long for security.");
        }
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String username, String role) {
        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey())
                .compact();
    }

    public String extractUsername(String token) {
        return parseToken(token).getPayload().getSubject();
    }

    public String extractRole(String token) {
        return parseToken(token).getPayload().get("role", String.class);
    }

    public boolean isTokenValid(String token, String username) {
        try {
            return username.equals(extractUsername(token)) && !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        return parseToken(token).getPayload().getExpiration().before(new Date());
    }

    // Helper method - this fixes the parserBuilder / parseClaimsJws error
    private Jws<Claims> parseToken(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getSigningKey())   // Modern way instead of setSigningKey
                .build()
                .parseSignedClaims(token);     // parseSignedClaims instead of parseClaimsJws
    }
}