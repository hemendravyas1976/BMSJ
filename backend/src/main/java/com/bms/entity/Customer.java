package com.bms.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import com.bms.converter.OrganisationSizeConverter;
import com.bms.enums.OrganisationSize;
import java.time.Instant;

@Entity
@Table(name = "customers")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String name;

	@Column(nullable = false, unique = true, length = 180)
	private String email;

	@Column(length = 20)
	private String phone;

	@Convert(converter = OrganisationSizeConverter.class)
	@Column(name = "organisation_size", nullable = false)
	private OrganisationSize organisationSize;

	@Column(name = "is_active", nullable = false)
	private boolean active = true;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	@Column(name = "updated_at", nullable = false)
	private Instant updatedAt;

	public Customer(String name, String email, String phone, OrganisationSize organisationSize) {
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.organisationSize = organisationSize;
	}

	@PrePersist
	void onCreate() {
		Instant now = Instant.now();
		createdAt = now;
		updatedAt = now;
	}

	@PreUpdate
	void onUpdate() {
		updatedAt = Instant.now();
	}

	public void update(String name, String email, String phone, OrganisationSize organisationSize, boolean active) {
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.organisationSize = organisationSize;
		this.active = active;
	}
}