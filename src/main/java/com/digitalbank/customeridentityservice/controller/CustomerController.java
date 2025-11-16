package com.digitalbank.customeridentityservice.controller;

import com.digitalbank.customeridentityservice.entity.Customer;
import com.digitalbank.customeridentityservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @Value("${server.port}")
    private String runningPort;

    public ResponseEntity<Customer> getCustomerByUuid(@PathVariable String uuid){
        return customerService.getCustomerByUuid(uuid)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        // The controller just calls the service
        Customer savedCustomer = customerService.createNewCustomer(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/status")
    public String getStatus() {
        return "Customer Identity Service is UP and running on port " + runningPort;
    }
}
