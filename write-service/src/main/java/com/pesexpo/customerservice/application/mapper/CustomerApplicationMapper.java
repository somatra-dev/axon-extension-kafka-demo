package com.pesexpo.customerservice.application.mapper;

import com.pesexpo.common.valueobject.CustomerId;
import com.pesexpo.customerservice.application.dto.create.CreateCustomer;
import com.pesexpo.customerservice.data.entity.CustomerEntity;
import com.pesexpo.customerservice.domain.command.CreateCustomerCommand;
import com.pesexpo.customerservice.domain.event.CustomerCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerApplicationMapper {

    CreateCustomerCommand fromCreateCustomerToCreateCustomerCommand(CustomerId customerId, CreateCustomer createCustomer);

    @Mapping(source = "customerId.value", target = "customerId")
    @Mapping(target = "kyc.customer", ignore = true)
    @Mapping(target = "address.customer", ignore = true)
    @Mapping(target = "contact.customer", ignore = true)
    @Mapping(target = "customerSegment", ignore = true)
    @Mapping(target = "failureMessages", ignore = true)
    CustomerEntity fromCustomerCreatedEventToCustomerEntity(CustomerCreatedEvent customerCreatedEvent);
}
