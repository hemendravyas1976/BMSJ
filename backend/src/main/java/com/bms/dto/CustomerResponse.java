package com.bms.dto;

import java.time.Instant;

public record CustomerResponse(Long id, String name, String email, String phone, boolean active, Instant createdAt,
		Instant updatedAt) {
}
