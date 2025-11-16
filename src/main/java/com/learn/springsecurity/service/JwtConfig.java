package com.learn.springsecurity.service;

import org.springframework.stereotype.Service;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;
import java.util.Map;

import static com.learn.springsecurity.constant.IConstantKeys.RANDOM_CONSTANT_KEY;

@Service
public class JwtConfig {

    private static final String SECRET_KEY = RANDOM_CONSTANT_KEY; // Use env/config in prod
    private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour

    // Generate signing key
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // Generate JWT token with username, name, email
    public String generateToken(String username, String name, String email) {
        return Jwts.builder()
                .setSubject(username)
                .claim("name", name)
                .claim("email", email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Validate token (checks signature and expiry)
    public boolean validateToken(String token, String username) {
        try {
            Claims claims = extractAllClaims(token);
            String tokenUsername = claims.getSubject();
            Date expiration = claims.getExpiration();
            return (tokenUsername.equals(username) && !expiration.before(new Date()));
        } catch (Exception e) {
            return false;
        }
    }

    // Extract all claims from token
    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Extract specific values from token
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public String extractName(String token) {
        return extractAllClaims(token).get("name", String.class);
    }

    public String extractEmail(String token) {
        return extractAllClaims(token).get("email", String.class);
    }

}
