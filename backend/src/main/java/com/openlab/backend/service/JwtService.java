package com.openlab.backend.service;

import com.openlab.backend.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import com.openlab.backend.config.JwtProperties;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
    private final JwtProperties jwtProperties;
    private final SecretKey key;

    public JwtService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.key = Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    public String ensure(User user) {
        return this.generate(user, jwtProperties.getAccessTokenValiditySeconds());
    }

    public Claims claims(@NonNull String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }

    public boolean validate(@NonNull String token) {
        try {
            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private String generate(@NonNull User user, Long tokenValiditySeconds) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + tokenValiditySeconds * 1000);

        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("firstname", user.getFirstname())
                .claim("lastname", user.getLastname())
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(key)
                .compact();
    }
}
