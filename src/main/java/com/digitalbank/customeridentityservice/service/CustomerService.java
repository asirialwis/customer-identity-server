package com.digitalbank.customeridentityservice.service;

import com.digitalbank.customeridentityservice.entity.Customer;

import java.util.Optional;

public interface CustomerService {
    Customer createNewCustomer(Customer customer);
    Optional<Customer>getCustomerByUuid(String customerUuid);
}
