package com.pesexpo.customerservice.rest;

import com.pesexpo.customerservice.application.dto.create.CreateCustomer;
import com.pesexpo.customerservice.application.dto.response.ChangePhoneNumberResponse;
import com.pesexpo.customerservice.application.dto.response.ResponseCustomer;
import com.pesexpo.customerservice.application.dto.update.ChangePhoneNumberRequest;
import com.pesexpo.customerservice.application.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService customerService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseCustomer createCustomer(@Valid @RequestBody CreateCustomer createCustomer) {
        log.info("Create Customer Command: {}", createCustomer);
        return customerService.createCustomer(createCustomer);
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{customerId}/phone-number")
    public ChangePhoneNumberResponse changePhoneNumber(@PathVariable UUID customerId,
                                                       @Valid @RequestBody ChangePhoneNumberRequest request) {
        log.info("Change Phone Number Command: {}", request);
        return customerService.changePhoneNumber(customerId, request);
    }

}
