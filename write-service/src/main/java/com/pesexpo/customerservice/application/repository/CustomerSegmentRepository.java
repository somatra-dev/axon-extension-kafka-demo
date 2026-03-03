package com.pesexpo.customerservice.application.repository;

import com.pesexpo.customerservice.data.entity.CustomerSegmentEntity;
import com.pesexpo.customerservice.domain.valueobject.CustomerSegmentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerSegmentRepository
        extends JpaRepository<CustomerSegmentEntity, UUID> {

    boolean existsCustomerSegmentByCustomerSegmentType(CustomerSegmentType customerSegmentType);
}
