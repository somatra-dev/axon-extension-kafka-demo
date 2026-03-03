package com.pesexpo.servicequery.rest.service;

import com.pesexpo.servicequery.projection.query.CustomerPageQueryResponse;

import java.util.List;
import java.util.UUID;

public interface CustomerQueryService {

    CustomerPageQueryResponse findAll(int pageNumber, int pageSize);

    List<?> customerHistory(UUID customerId);
}
