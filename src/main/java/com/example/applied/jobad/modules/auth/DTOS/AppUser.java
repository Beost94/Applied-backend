package com.example.applied.jobad.modules.auth.DTOS;

import java.util.UUID;

public record AppUser(
    UUID id,
    String email,
    String passwordHash,
    String role
){}

