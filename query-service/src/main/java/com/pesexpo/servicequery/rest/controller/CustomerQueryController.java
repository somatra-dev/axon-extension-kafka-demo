package com.pesexpo.servicequery.rest.controller;

import com.pesexpo.servicequery.projection.query.CustomerPageQueryResponse;
import com.pesexpo.servicequery.rest.service.CustomerQueryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryController {

    private final CustomerQueryService customerQueryService;

    @GetMapping
    public CustomerPageQueryResponse findAll(
            @RequestParam(defaultValue = "0", required = false) int pageNumber,
            @RequestParam(defaultValue = "5", required = false) int pageSize
    ) {
        return customerQueryService.findAll(pageNumber, pageSize);
    }

    @GetMapping("/{customerId}/history")
    public List<?> getCustomerHistory(@PathVariable UUID customerId) {

        return customerQueryService.customerHistory(customerId);

    }

}
