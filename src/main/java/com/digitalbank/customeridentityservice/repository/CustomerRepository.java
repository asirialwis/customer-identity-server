package com.digitalbank.customeridentityservice.repository;

import com.digitalbank.customeridentityservice.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Customer> findByCustomerUuid(String customerUuid);
}
