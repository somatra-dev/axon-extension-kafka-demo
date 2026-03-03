package com.pesexpo.customerservice.application.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.NonNull;

import java.util.UUID;

@Builder
public record ChangePhoneNumberResponse(

        @NonNull
        UUID customerId,
        @NotBlank
        String phoneNumber,
        @NotBlank
        String message
) {
}
