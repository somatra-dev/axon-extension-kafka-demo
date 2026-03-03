package com.pesexpo.customerservice.domain.valueobject;

import lombok.Builder;

import java.util.UUID;

@Builder
public record Address(
        UUID addressId,
        String line,
        String city,
        String country,
        String zipCode
) {
}
