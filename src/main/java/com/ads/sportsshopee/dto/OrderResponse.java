package com.ads.sportsshopee.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long id;
    private Double amount;
    private LocalDate billingDate;
    private String paymentMethod;
    private List<CartItemResponse> items;
}
