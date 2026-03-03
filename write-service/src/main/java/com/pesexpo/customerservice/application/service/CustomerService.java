package com.pesexpo.customerservice.application.service;

import com.pesexpo.customerservice.application.dto.create.CreateCustomer;
import com.pesexpo.customerservice.application.dto.response.ChangePhoneNumberResponse;
import com.pesexpo.customerservice.application.dto.response.ResponseCustomer;
import com.pesexpo.customerservice.application.dto.update.ChangePhoneNumberRequest;

import java.util.UUID;

public interface CustomerService {

    ResponseCustomer createCustomer(CreateCustomer createCustomer);
    ChangePhoneNumberResponse changePhoneNumber(UUID customerId, ChangePhoneNumberRequest changePhoneNumberRequest);

}
