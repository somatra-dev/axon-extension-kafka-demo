package com.pesexpo.servicequery.data.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "customer_read_model")
@Getter
@Setter
@NoArgsConstructor
public class CustomerReadEntity {

    @Id
    private UUID customerId;

    private String familyName;
    private String givenName;
    private String gender;
    private String primaryEmail;
    private String secondaryEmail;
    private LocalDate dob;
    private String phoneNumber;
    private String kycType;
    private String kycNumber;
    private String contactType;
    private String contactNumber;
    private String addressLine;
    private String city;
    private String country;
    private String zipCode;
    private String customerSegmentId;
    private String customerSegmentType;
}
