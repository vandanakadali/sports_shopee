
package com.ads.sportsshopee.service.impl;

import com.ads.sportsshopee.dto.*;
import com.ads.sportsshopee.entity.*;
import com.ads.sportsshopee.mapper.CustomerMapper;
import com.ads.sportsshopee.repository.CustomerRepository;
import com.ads.sportsshopee.repository.UserRepository;
import com.ads.sportsshopee.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepo;
    private final UserRepository userRepo;
    private final CustomerMapper mapper;

    @Override
    public CustomerResponse createCustomer(CustomerRequest req) {

        User user = userRepo.findById(req.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Customer customer = mapper.toEntity(req);
        customer.setUser(user);

        Customer saved = customerRepo.save(customer);

        CustomerResponse resp = mapper.toDto(saved);
        resp.setUserId(user.getId());
        return resp;
    }

    @Override
    public CustomerResponse getCustomer(Long id) {
        Customer c = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerResponse resp = mapper.toDto(c);
        resp.setUserId(c.getUser().getId());
        return resp;
    }
}
