package com.ads.sportsshopee.service;

import com.ads.sportsshopee.dto.OrderRequest;
import com.ads.sportsshopee.dto.OrderResponse;

public interface OrderService {
    OrderResponse createOrder(OrderRequest req);
    OrderResponse getById(Long id);
}
