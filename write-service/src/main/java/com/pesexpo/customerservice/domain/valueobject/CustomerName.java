package com.pesexpo.customerservice.domain.valueobject;

import lombok.Builder;

@Builder
public record CustomerName(
        String familyName,
        String givenName
) {
}
