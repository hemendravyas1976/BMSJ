package com.bms.service;

import com.bms.dto.*;
import com.bms.entity.Customer;
import com.bms.exception.*;
import com.bms.repository.CustomerRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class CustomerService {
	private final CustomerRepository repository;

	public CustomerService(CustomerRepository repository) {
		this.repository = repository;
	}

	public Page<CustomerResponse> getAll(String search, Pageable pageable) {
		Page<Customer> result = (search == null || search.isBlank()) ? repository.findAll(pageable)
				: repository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search.trim(), search.trim(),
						pageable);
		return result.map(this::toResponse);
	}

	public CustomerResponse getById(Long id) {
		return toResponse(find(id));
	}

	@Transactional
	public CustomerResponse create(CustomerRequest r) {
		String email = normalEmail(r.email());
		if (repository.existsByEmailIgnoreCase(email))
			throw new DuplicateResourceException("A customer with this email already exists");

		return toResponse(
				repository.save(new Customer(r.name().trim(), email, normalPhone(r.phone()), r.organisationSize())));
	}

	@Transactional
	public CustomerResponse update(Long id, CustomerRequest r) {
		Customer c = find(id);
		String email = normalEmail(r.email());
		if (repository.existsByEmailIgnoreCaseAndIdNot(email, id))
			throw new DuplicateResourceException("A customer with this email already exists");

		c.update(r.name().trim(), email, normalPhone(r.phone()), r.organisationSize(),
				r.active() == null || r.active());
		return toResponse(repository.save(c));
	}

	@Transactional
	public void delete(Long id) {
		repository.delete(find(id));
	}

	private Customer find(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
	}

	private String normalEmail(String e) {
		return e.trim().toLowerCase(Locale.ROOT);
	}

	private String normalPhone(String p) {
		return p == null || p.isBlank() ? null : p.trim();
	}

	private CustomerResponse toResponse(Customer c) {
	    return new CustomerResponse(
	            c.getId(), c.getName(), c.getEmail(), c.getPhone(),
	            c.getOrganisationSize(), c.isActive(),
	            c.getCreatedAt(), c.getUpdatedAt());
	}
}
