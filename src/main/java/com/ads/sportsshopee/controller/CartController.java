package com.ads.sportsshopee.controller;

import com.ads.sportsshopee.dto.*;
import com.ads.sportsshopee.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("/{customerId}/add")
    public ResponseEntity<CartResponse> add(@PathVariable Long customerId, @Valid @RequestBody CartItemRequest req) {
        return ResponseEntity.ok(cartService.addItem(customerId, req));
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CartResponse> view(@PathVariable Long customerId) {
        return ResponseEntity.ok(cartService.viewCart(customerId));
    }

    @PutMapping("/{customerId}/update")
    public ResponseEntity<CartResponse> update(@PathVariable Long customerId, @Valid @RequestBody CartItemRequest req) {
        return ResponseEntity.ok(cartService.updateItem(customerId, req));
    }

    @DeleteMapping("/{customerId}/remove/{productId}")
    public ResponseEntity<Void> remove(@PathVariable Long customerId, @PathVariable Long productId) {
        cartService.removeItem(customerId, productId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{customerId}/clear")
    public ResponseEntity<Void> clear(@PathVariable Long customerId) {
        cartService.clearCart(customerId);
        return ResponseEntity.noContent().build();
    }
}
