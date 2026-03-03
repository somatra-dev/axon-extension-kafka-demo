package com.pesexpo.customerservice.application.service.impl;

import com.pesexpo.common.valueobject.CustomerId;
import com.pesexpo.customerservice.application.dto.create.CreateCustomer;
import com.pesexpo.customerservice.application.dto.response.ChangePhoneNumberResponse;
import com.pesexpo.customerservice.application.dto.response.ResponseCustomer;
import com.pesexpo.customerservice.application.dto.update.ChangePhoneNumberRequest;
import com.pesexpo.customerservice.application.mapper.CustomerApplicationMapper;
import com.pesexpo.customerservice.application.service.CustomerService;
import com.pesexpo.customerservice.domain.command.ChangePhoneNumberCommand;
import com.pesexpo.customerservice.domain.command.CreateCustomerCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerApplicationMapper customerMapper;
    private final CommandGateway commandGateway;

    @Override
    public ResponseCustomer createCustomer(CreateCustomer createCustomer) {
        CreateCustomerCommand createCustomerCommand =
                customerMapper.fromCreateCustomerToCreateCustomerCommand(new CustomerId(UUID.randomUUID()), createCustomer);
        log.info("Create Customer Command: {}", createCustomerCommand);

        CustomerId result = commandGateway.sendAndWait(createCustomerCommand);
        log.info("Create Customer Result: {}", result);

        return ResponseCustomer.builder()
                .customerId(createCustomerCommand.customerId().value())
                .message("Customer Created Successfully")
                .build();
    }

    @Override
    public ChangePhoneNumberResponse changePhoneNumber(UUID customerId, ChangePhoneNumberRequest changePhoneNumberRequest) {
        // 1. Transfer Data from request body to command
        ChangePhoneNumberCommand changePhoneNumberCommand = ChangePhoneNumberCommand.builder()
                .customerId(new CustomerId(customerId))
                .phoneNumber(changePhoneNumberRequest.phoneNumber())
                .build();
        log.info("Change Phone Number Command: {}", changePhoneNumberCommand);

        commandGateway.sendAndWait(changePhoneNumberCommand);
        log.info("Change Phone Number Command completed for customerId={}", customerId);

        return ChangePhoneNumberResponse.builder()
                .customerId(customerId)
                .phoneNumber(changePhoneNumberCommand.phoneNumber())
                .message("Change Phone Number Successfully")
                .build();
    }
}
