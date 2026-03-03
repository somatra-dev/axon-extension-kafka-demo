package com.pesexpo.customerservice.application.dto.create;

import com.pesexpo.common.valueobject.CustomerSegmentId;
import com.pesexpo.customerservice.domain.valueobject.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.NonNull;

import java.time.LocalDate;

@Builder
public record CreateCustomer(

        @NonNull
        CustomerName name,
        @NonNull
        CustomerGender gender,
        @NonNull
        CustomerEmail email,
        @NonNull
        LocalDate dob,
        @NonNull
        Kyc kyc,
        @NotBlank
        String phoneNumber,
        @NonNull
        Contact contact,
        @NonNull
        Address address,
        @NonNull
        CustomerSegmentId customerSegmentId
) {
}
