package com.ads.sportsshopee.service;

import com.ads.sportsshopee.dto.CartItemRequest;
import com.ads.sportsshopee.dto.CartResponse;

public interface CartService {
    CartResponse addItem(Long customerId, CartItemRequest req);
    CartResponse viewCart(Long customerId);
    CartResponse updateItem(Long customerId, CartItemRequest req);
    void removeItem(Long customerId, Long productId);
    void clearCart(Long customerId);
}
