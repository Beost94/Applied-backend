package com.example.applied.jobad.modules.auth;

import com.example.applied.jobad.modules.auth.DTOS.AppUser;
import com.example.applied.jobad.exceptions.InvalidCredentialsException;
import com.example.applied.jobad.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            AuthUserRepository appUserRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String login(String email, String rawPassword) {
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        boolean passwordMatches = passwordEncoder.matches(
                rawPassword,
                user.passwordHash()
        );

        if (!passwordMatches) {
            throw new InvalidCredentialsException();
        }

        return jwtService.generateAccessToken(
                user.id(),
                user.email(),
                user.role()
        );
    }
}