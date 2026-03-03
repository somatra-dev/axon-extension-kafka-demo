package com.pesexpo.customerservice.application.listener;

import com.pesexpo.customerservice.application.mapper.CustomerApplicationMapper;
import com.pesexpo.customerservice.application.repository.CustomerApplicationRepository;
import com.pesexpo.customerservice.application.repository.CustomerSegmentRepository;
import com.pesexpo.customerservice.data.entity.CustomerEntity;
import com.pesexpo.customerservice.data.entity.CustomerSegmentEntity;
import com.pesexpo.customerservice.domain.event.CustomerCreatedEvent;
import com.pesexpo.customerservice.domain.event.CustomerPhoneNumberChangedEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CustomerListener {

    private final CustomerApplicationMapper customerApplicationMapper;
    private final CustomerApplicationRepository customerApplicationRepository;
    private final CustomerSegmentRepository customerSegmentRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {

        log.info("Before: Received Customer Created Event" + event);
        CustomerEntity customerEntity =
                customerApplicationMapper.fromCustomerCreatedEventToCustomerEntity(event);

        // set customer_id to each relationship with CustomerEntity
        if (customerEntity.getAddress() != null) {
            customerEntity.getAddress().setCustomer(customerEntity);
        }
        if (customerEntity.getContact() != null) {
            customerEntity.getContact().setCustomer(customerEntity);
        }
        if (customerEntity.getKyc() != null) {
            customerEntity.getKyc().setCustomer(customerEntity);
        }

        // Validation CustomerSegment from DB
        CustomerSegmentEntity customerSegment = customerSegmentRepository.findById(event.customerSegmentId().value())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer Segment Not Found"));
        // set customerSegment to CustomerEntity
        customerEntity.setCustomerSegment(customerSegment);

        // save CustomerEntity to DB
        customerApplicationRepository.save(customerEntity);
        log.info("After: Saved Customer Created Event" + event);
    }

    @EventHandler
    public void on(CustomerPhoneNumberChangedEvent event) {
        CustomerEntity customerEntity = customerApplicationRepository.findById(event.customerId().value())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer Not Found"));
        customerEntity.setPhoneNumber(event.phoneNumber());
        customerApplicationRepository.save(customerEntity);
    }
}
