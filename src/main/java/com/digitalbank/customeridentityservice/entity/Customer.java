package com.digitalbank.customeridentityservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerUuid;
    private String firstName;
    private String lastName;
    private String email;
    private String kycStatus;

}
