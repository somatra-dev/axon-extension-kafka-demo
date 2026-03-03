package com.pesexpo.servicequery.data.repository;

import com.pesexpo.servicequery.data.entity.CustomerReadEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerReadRepository extends JpaRepository<CustomerReadEntity, UUID> {
}
