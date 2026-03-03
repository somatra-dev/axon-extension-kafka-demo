package com.pesexpo.customerservice.domain.command;

import com.pesexpo.common.valueobject.CustomerId;
import com.pesexpo.common.valueobject.CustomerSegmentId;
import com.pesexpo.customerservice.domain.valueobject.*;
import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;

@Builder
public record CreateCustomerCommand(
        @TargetAggregateIdentifier
        CustomerId customerId,
        CustomerName name,
        CustomerGender gender,
        CustomerEmail email,
        LocalDate dob,
        Kyc kyc,
        String phoneNumber,
        Contact contact,
        Address address,
        CustomerSegmentId customerSegmentId
) {
}
