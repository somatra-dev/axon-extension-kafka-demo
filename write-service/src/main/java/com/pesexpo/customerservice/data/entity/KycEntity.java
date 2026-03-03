package com.pesexpo.customerservice.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Setter
@Getter
@NoArgsConstructor
@Table(name = "kycs")
public class KycEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID kycId;

    private String type;
    private String number;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;
}
