package com.example.applied.jobad.security;

import com.example.applied.jobad.modules.auth.DTOS.CorsProperties;
import com.example.applied.jobad.modules.auth.DTOS.JwtProperties;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final JwtProperties jwtProperties;

    public JwtService(
            JwtEncoder jwtEncoder,
            JwtProperties jwtProperties

    ) {
        this.jwtEncoder = jwtEncoder;
        this.jwtProperties = jwtProperties;

    }

    public String generateAccessToken(UUID userId, String email, String role) {
        Instant now = Instant.now();

        Instant expiresAt = now.plus(
                jwtProperties.accessTokenExpirationMinutes(),
                ChronoUnit.MINUTES
        );

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(jwtProperties.issuer())
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(userId.toString())
                .claim("email", email)
                .claim("role", role)
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        return jwtEncoder
                .encode(JwtEncoderParameters.from(header, claims))
                .getTokenValue();
    }
}