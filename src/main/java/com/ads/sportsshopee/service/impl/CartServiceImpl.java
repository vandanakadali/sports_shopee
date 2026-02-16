package com.ads.sportsshopee.service.impl;

import com.ads.sportsshopee.dto.*;
import com.ads.sportsshopee.entity.*;
import com.ads.sportsshopee.repository.*;
import com.ads.sportsshopee.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CustomerRepository customerRepo;
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;
    private final CartItemRepository cartItemRepo;

    @Override
    @Transactional
    public CartResponse addItem(Long customerId, CartItemRequest req) {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Cart cart = cartRepo.findById(customer.getId()).orElseGet(() -> {
            Cart c = new Cart();
            c.setCustomer(customer);
            return cartRepo.save(c);
        });

        Product product = productRepo.findById(req.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
        Optional<CartItem> existing = cart.getItems().stream().filter(i -> i.getProduct().getId().equals(req.getProductId())).findFirst();
        CartItem item;
        if (existing.isPresent()) {
            item = existing.get();
            item.setQuantity(item.getQuantity() + req.getQuantity());
            item.setTotal(item.getQuantity() * item.getPrice());
            cartItemRepo.save(item);
        } else {
            item = CartItem.builder()
                    .product(product)
                    .quantity(req.getQuantity())
                    .price(product.getPriceAfterDiscount() != null ? product.getPriceAfterDiscount() : product.getMrp())
                    .total(req.getQuantity() * (product.getPriceAfterDiscount() != null ? product.getPriceAfterDiscount() : product.getMrp()))
                    .cart(cart)
                    .build();
            cart.getItems().add(item);
            cartRepo.save(cart);
        }
        return viewCart(customerId);
    }

    @Override
    public CartResponse viewCart(Long customerId) {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Cart cart = cartRepo.findById(customer.getId()).orElseGet(() -> {
            Cart c = new Cart();
            c.setCustomer(customer);
            return cartRepo.save(c);
        });
        double total = cart.getItems().stream().mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0).sum();
        var items = cart.getItems().stream().map(i -> CartItemResponse.builder()
                .id(i.getId())
                .productId(i.getProduct().getId())
                .productName(i.getProduct().getProductName())
                .quantity(i.getQuantity())
                .price(i.getPrice())
                .total(i.getTotal())
                .build()).toList();
        return CartResponse.builder().id(cart.getId()).items(items).total(total).build();
    }

    @Override
    @Transactional
    public CartResponse updateItem(Long customerId, CartItemRequest req) {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Cart cart = cartRepo.findById(customer.getId()).orElseThrow(() -> new RuntimeException("Cart not found"));
        CartItem item = cart.getItems().stream().filter(i -> i.getProduct().getId().equals(req.getProductId())).findFirst().orElseThrow(() -> new RuntimeException("Item not in cart"));
        item.setQuantity(req.getQuantity());
        item.setTotal(item.getQuantity() * item.getPrice());
        cartItemRepo.save(item);
        return viewCart(customerId);
    }

    @Override
    @Transactional
    public void removeItem(Long customerId, Long productId) {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Cart cart = cartRepo.findById(customer.getId()).orElseThrow(() -> new RuntimeException("Cart not found"));
        CartItem item = cart.getItems().stream().filter(i -> i.getProduct().getId().equals(productId)).findFirst().orElseThrow(() -> new RuntimeException("Item not in cart"));
        cart.getItems().remove(item);
        cartItemRepo.delete(item);
    }

    @Override
    @Transactional
    public void clearCart(Long customerId) {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        Cart cart = cartRepo.findById(customer.getId()).orElseThrow(() -> new RuntimeException("Cart not found"));
        cart.getItems().clear();
        cartRepo.save(cart);
    }
}
