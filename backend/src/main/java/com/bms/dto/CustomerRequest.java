package com.bms.dto;

import com.bms.enums.OrganisationSize;
import jakarta.validation.constraints.*;

public record CustomerRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 180) String email,
        @Size(max = 20) String phone,
        @NotNull OrganisationSize organisationSize,
        Boolean active
) {
}