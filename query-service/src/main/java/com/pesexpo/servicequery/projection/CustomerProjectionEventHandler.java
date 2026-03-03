package com.pesexpo.servicequery.projection;

import com.pesexpo.customerservice.domain.event.CustomerCreatedEvent;
import com.pesexpo.customerservice.domain.event.CustomerPhoneNumberChangedEvent;
import com.pesexpo.servicequery.data.entity.CustomerReadEntity;
import com.pesexpo.servicequery.data.repository.CustomerReadRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
@ProcessingGroup("customer-kafka-projection-v2")
public class CustomerProjectionEventHandler {

    private final CustomerReadRepository repository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        CustomerReadEntity entity = repository.findById(event.customerId().value())
                .orElseGet(CustomerReadEntity::new);

        entity.setCustomerId(event.customerId().value());
        entity.setFamilyName(event.name() != null ? event.name().familyName() : null);
        entity.setGivenName(event.name() != null ? event.name().givenName() : null);
        entity.setGender(event.gender() != null ? event.gender().name() : null);
        entity.setPrimaryEmail(event.email() != null ? event.email().primaryEmail() : null);
        entity.setSecondaryEmail(event.email() != null ? event.email().secondaryEmail() : null);
        entity.setDob(event.dob());
        entity.setPhoneNumber(event.phoneNumber());
        entity.setKycType(event.kyc() != null ? event.kyc().type() : null);
        entity.setKycNumber(event.kyc() != null ? event.kyc().number() : null);
        entity.setContactType(event.contact() != null ? event.contact().type() : null);
        entity.setContactNumber(event.contact() != null ? event.contact().number() : null);
        entity.setAddressLine(event.address() != null ? event.address().line() : null);
        entity.setCity(event.address() != null ? event.address().city() : null);
        entity.setCountry(event.address() != null ? event.address().country() : null);
        entity.setZipCode(event.address() != null ? event.address().zipCode() : null);
        entity.setCustomerSegmentId(event.customerSegmentId() != null ? event.customerSegmentId().value().toString() : null);
        entity.setCustomerSegmentType(null);

        repository.save(entity);
    }

    @EventHandler
    public void on(CustomerPhoneNumberChangedEvent event) {
        CustomerReadEntity entity = repository.findById(event.customerId().value())
                .orElseGet(CustomerReadEntity::new);

        entity.setCustomerId(event.customerId().value());
        entity.setPhoneNumber(event.phoneNumber());

        repository.save(entity);
    }
}
