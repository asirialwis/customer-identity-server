package com.digitalbank.customeridentityservice.service;

import com.digitalbank.customeridentityservice.entity.Customer;
import com.digitalbank.customeridentityservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer createNewCustomer(Customer customer) {
        customer.setCustomerUuid(UUID.randomUUID().toString());
        return customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> getCustomerByUuid(String uuid) {
        return customerRepository.findByCustomerUuid(uuid);
    }
}
