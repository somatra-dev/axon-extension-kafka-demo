package com.pesexpo.servicequery.rest.service.impl;

import com.pesexpo.common.valueobject.EventHistory;
import com.pesexpo.servicequery.projection.GetCustomerQuery;
import com.pesexpo.servicequery.projection.query.CustomerPageQueryResponse;
import com.pesexpo.servicequery.rest.service.CustomerQueryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryServiceImpl implements CustomerQueryService {

    private final QueryGateway queryGateway;
    private final EventStore eventStore;

    @Override
    public List<?> customerHistory(UUID customerId) {
        return eventStore.readEvents(customerId.toString())
                .asStream()
                .map(event ->
                        new EventHistory(event.getPayloadType(),
                                event.getPayload()))
                .toList();
    }

    @Override
    public CustomerPageQueryResponse findAll(int pageNumber, int pageSize) {

        GetCustomerQuery getCustomerQuery = new GetCustomerQuery();
        getCustomerQuery.setPageNumber(pageNumber);
        getCustomerQuery.setPageSize(pageSize);

        return queryGateway.query(
                getCustomerQuery,
                ResponseTypes.instanceOf(CustomerPageQueryResponse.class)
        ).join();
    }
}
