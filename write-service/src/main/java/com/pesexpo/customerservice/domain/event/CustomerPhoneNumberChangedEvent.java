package com.pesexpo.customerservice.domain.event;


import com.pesexpo.common.valueobject.CustomerId;

public record CustomerPhoneNumberChangedEvent(
        CustomerId customerId,
        String phoneNumber
) {
}
