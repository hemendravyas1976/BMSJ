package com.bms.repository;

import com.bms.entity.Customer;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	boolean existsByEmailIgnoreCase(String email);

	boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

	Page<Customer> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email,
			Pageable pageable);
}
