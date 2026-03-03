package com.pesexpo.customerservice.data.init;

import com.pesexpo.customerservice.application.repository.CustomerSegmentRepository;
import com.pesexpo.customerservice.data.entity.CustomerSegmentEntity;
import com.pesexpo.customerservice.domain.valueobject.CustomerSegmentType;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class CustomerSegmentInit {

    private final CustomerSegmentRepository repository;

    public CustomerSegmentInit(CustomerSegmentRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() {
        if (!repository.existsCustomerSegmentByCustomerSegmentType(CustomerSegmentType.NORMAL)) {
            CustomerSegmentEntity record = new CustomerSegmentEntity();
            record.setCustomerSegmentType(CustomerSegmentType.NORMAL);
            repository.save(record);
        }
    }
}
