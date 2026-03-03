package com.pesexpo.servicequery.projection.query;

import java.time.LocalDate;
import java.util.UUID;

public record CustomerResponse(
        UUID customerId,
        String familyName,
        String givenName,
        String gender,
        String primaryEmail,
        String secondaryEmail,
        LocalDate dob,
        String phoneNumber,
        String kycType,
        String kycNumber,
        String contactType,
        String contactNumber,
        String addressLine,
        String city,
        String country,
        String zipCode,
        String customerSegmentId,
        String customerSegmentType
) {
}
