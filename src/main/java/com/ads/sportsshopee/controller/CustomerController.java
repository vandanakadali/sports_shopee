
package com.ads.sportsshopee.controller;

import com.ads.sportsshopee.dto.CustomerRequest;
import com.ads.sportsshopee.dto.CustomerResponse;
import com.ads.sportsshopee.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@RequestBody CustomerRequest req) {
        return ResponseEntity.ok(service.createCustomer(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCustomer(id));
    }
}
