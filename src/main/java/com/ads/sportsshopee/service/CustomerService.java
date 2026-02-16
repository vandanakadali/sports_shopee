
package com.ads.sportsshopee.service;

import com.ads.sportsshopee.dto.CustomerRequest;
import com.ads.sportsshopee.dto.CustomerResponse;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest req);
    CustomerResponse getCustomer(Long id);
}
