package com.bms.dto;

import com.bms.enums.OrganisationSize;
import java.time.Instant;

public record CustomerResponse(
        Long id,
        String name,
        String email,
        String phone,
        OrganisationSize organisationSize,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
}