package com.pesexpo.customerservice.application.repository;

import com.pesexpo.customerservice.data.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerApplicationRepository
        extends JpaRepository<CustomerEntity, UUID> {
}
