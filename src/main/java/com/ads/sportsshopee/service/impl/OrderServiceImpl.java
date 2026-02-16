package com.ads.sportsshopee.service.impl;

import com.ads.sportsshopee.dto.*;
import com.ads.sportsshopee.entity.*;
import com.ads.sportsshopee.repository.*;
import com.ads.sportsshopee.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final PaymentRepository paymentRepo;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest req) {
        Customer customer = customerRepo.findById(req.getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
        Order order = new Order();
        order.setCustomer(customer);
        order.setBillingDate(LocalDate.now());
        order.setPaymentMethod(req.getPaymentMethod());
        order.setStatus("PLACED");

        double totalAmount = 0.0;
        List<OrderItem> items = new ArrayList<>();
        if (req.getItems() != null) {
            for (CartItemRequest ir : req.getItems()) {
                Product product = productRepo.findById(ir.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
                OrderItem oi = new OrderItem();
                oi.setProduct(product);
                oi.setProductName(product.getProductName());
                oi.setQuantity(ir.getQuantity());
                double price = product.getPriceAfterDiscount() != null ? product.getPriceAfterDiscount() : product.getMrp();
                oi.setPrice(price);
                oi.setTotal(price * ir.getQuantity());
                oi.setOrder(order);
                items.add(oi);
                totalAmount += oi.getTotal();
                if (product.getQuantity() != null) {
                    product.setQuantity(product.getQuantity() - ir.getQuantity());
                    productRepo.save(product);
                }
            }
        }
        order.setAmount(totalAmount);
        order.setItems(items);
        Order saved = orderRepo.save(order);

        Payment payment = new Payment();
        payment.setType(req.getPaymentMethod());
        payment.setStatus("PENDING");
        payment = paymentRepo.save(payment);
        saved.setPayment(payment);
        saved = orderRepo.save(saved);

        OrderResponse resp = OrderResponse.builder()
                .id(saved.getId())
                .amount(saved.getAmount())
                .billingDate(saved.getBillingDate())
                .paymentMethod(saved.getPaymentMethod())
                .items(saved.getItems().stream().map(i -> CartItemResponse.builder()
                        .id(i.getId())
                        .productId(i.getProduct().getId())
                        .productName(i.getProductName())
                        .quantity(i.getQuantity())
                        .price(i.getPrice())
                        .total(i.getTotal())
                        .build()).toList())
                .build();
        return resp;
    }

    @Override
    public OrderResponse getById(Long id) {
        return orderRepo.findById(id).map(o -> OrderResponse.builder()
                .id(o.getId())
                .amount(o.getAmount())
                .billingDate(o.getBillingDate())
                .paymentMethod(o.getPaymentMethod())
                .items(o.getItems().stream().map(i -> CartItemResponse.builder()
                        .id(i.getId())
                        .productId(i.getProduct().getId())
                        .productName(i.getProductName())
                        .quantity(i.getQuantity())
                        .price(i.getPrice())
                        .total(i.getTotal())
                        .build()).toList())
                .build()).orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
