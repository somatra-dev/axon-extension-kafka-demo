package com.pesexpo.customerservice.domain.aggregate;

import com.pesexpo.common.valueobject.CustomerId;
import com.pesexpo.common.valueobject.CustomerSegmentId;
import com.pesexpo.customerservice.domain.command.ChangePhoneNumberCommand;
import com.pesexpo.customerservice.domain.command.CreateCustomerCommand;
import com.pesexpo.customerservice.domain.event.CustomerCreatedEvent;
import com.pesexpo.customerservice.domain.event.CustomerPhoneNumberChangedEvent;
import com.pesexpo.customerservice.domain.valueobject.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
@Aggregate(snapshotTriggerDefinition = "snapshotTriggerDefinition")
@Slf4j
public class CustomerAggregate {

    @AggregateIdentifier
    private CustomerId customerId;
    private CustomerName name;
    private CustomerGender gender;
    private CustomerEmail email;
    private LocalDate dob;
    private Kyc kyc;
    private String phoneNumber;
    private Contact contact;
    private Address address;
    private CustomerSegmentId customerSegmentId;
    List<String> failMessages;


    // Domain logic for create customer
    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand createCustomerCommand){
        // Perform domain logic
        // Validation Email
        // Validation PhoneNumber

        // Publish event -> CustomerCreatedEvent
        CustomerCreatedEvent customerCreatedEvent = CustomerCreatedEvent.builder()
                .customerId(createCustomerCommand.customerId())
                .name(createCustomerCommand.name())
                .gender(createCustomerCommand.gender())
                .email(createCustomerCommand.email())
                .dob(createCustomerCommand.dob())
                .kyc(createCustomerCommand.kyc())
                .phoneNumber(createCustomerCommand.phoneNumber())
                .contact(createCustomerCommand.contact())
                .address(createCustomerCommand.address())
                .customerSegmentId(createCustomerCommand.customerSegmentId())
                .build();
        // apply axon lifeCycle with DB
        AggregateLifecycle.apply(customerCreatedEvent);
    }

    @CommandHandler
    public void updatePhoneNumber(ChangePhoneNumberCommand changePhoneNumberCommand) {
        log.info("Changing phone number to '{}'", changePhoneNumberCommand);

        CustomerPhoneNumberChangedEvent phoneNumberChangedEvent =
                new CustomerPhoneNumberChangedEvent(
                        changePhoneNumberCommand.customerId(),
                        changePhoneNumberCommand.phoneNumber()
                );
        AggregateLifecycle.apply(phoneNumberChangedEvent);

    }

    // Write to DB
    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.customerId = event.customerId();
        this.name = event.name();
        this.gender = event.gender();
        this.email = event.email();
        this.dob = event.dob();
        this.kyc = event.kyc();
        this.phoneNumber = event.phoneNumber();
        this.contact = event.contact();
        this.address = event.address();
        this.customerSegmentId = event.customerSegmentId();

    }

    @EventSourcingHandler
    public void on(CustomerPhoneNumberChangedEvent event) {
        this.customerId = event.customerId();
        this.phoneNumber = event.phoneNumber();
    }

}
