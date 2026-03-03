package com.pesexpo.customerservice.application.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record ResponseCustomer(
        @NonNull
        UUID customerId,
        @NotBlank
        String message
) {
}
