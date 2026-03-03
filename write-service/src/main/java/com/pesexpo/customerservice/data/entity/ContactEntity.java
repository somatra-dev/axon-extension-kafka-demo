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
@Table(name = "contacts")
public class ContactEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID contactId;

    private String type;
    private String number;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

}
