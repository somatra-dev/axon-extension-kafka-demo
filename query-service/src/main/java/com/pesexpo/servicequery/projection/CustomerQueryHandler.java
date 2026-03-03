package com.pesexpo.servicequery.projection;

import com.pesexpo.servicequery.data.entity.CustomerReadEntity;
import com.pesexpo.servicequery.data.repository.CustomerReadRepository;
import com.pesexpo.servicequery.projection.query.CustomerPageQueryResponse;
import com.pesexpo.servicequery.projection.query.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {

    private final CustomerReadRepository repository;

    @QueryHandler
    public CustomerPageQueryResponse getCustomers(GetCustomerQuery getCustomerQuery) {
        Pageable pageable = PageRequest.of(
                getCustomerQuery.getPageNumber(),
                getCustomerQuery.getPageSize(),
                Sort.by(Sort.Direction.DESC, "dob")
        );

        Page<CustomerReadEntity> customerEntityPage = repository.findAll(pageable);
        Page<CustomerResponse> customerResponsePage = customerEntityPage.map(this::toResponse);

        return new CustomerPageQueryResponse(
                customerResponsePage.getContent(),
                customerResponsePage.getNumber(),
                customerResponsePage.getSize(),
                customerResponsePage.getTotalElements(),
                customerResponsePage.getTotalPages(),
                customerResponsePage.isFirst(),
                customerResponsePage.isLast()
        );
    }

    private CustomerResponse toResponse(CustomerReadEntity entity) {
        return new CustomerResponse(
                entity.getCustomerId(),
                entity.getFamilyName(),
                entity.getGivenName(),
                entity.getGender(),
                entity.getPrimaryEmail(),
                entity.getSecondaryEmail(),
                entity.getDob(),
                entity.getPhoneNumber(),
                entity.getKycType(),
                entity.getKycNumber(),
                entity.getContactType(),
                entity.getContactNumber(),
                entity.getAddressLine(),
                entity.getCity(),
                entity.getCountry(),
                entity.getZipCode(),
                entity.getCustomerSegmentId(),
                entity.getCustomerSegmentType()
        );
    }
}
