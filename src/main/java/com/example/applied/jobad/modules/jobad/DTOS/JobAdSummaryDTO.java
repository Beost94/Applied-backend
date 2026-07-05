package com.example.applied.jobad.modules.jobad.DTOS;

public record JobAdSummaryDTO(
        Long id,
        String applicationDeadline,
        String title,
        String companyName,
        String url,
        boolean isActive
){}