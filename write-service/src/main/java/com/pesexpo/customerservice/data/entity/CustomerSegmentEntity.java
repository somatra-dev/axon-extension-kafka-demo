package com.pesexpo.customerservice.data.entity;

import com.pesexpo.customerservice.domain.valueobject.CustomerSegmentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Setter
@Getter
@NoArgsConstructor
@Table(name = "customer_segments")
public class CustomerSegmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID customerSegmentId;

    @Enumerated(EnumType.STRING)
    private CustomerSegmentType customerSegmentType;

    @OneToMany(mappedBy = "customerSegment", cascade = CascadeType.ALL)
    private List<CustomerEntity> customer;
}
