package com.ads.sportsshopee.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    private Long customerId;
    private List<CartItemRequest> items;
    private String paymentMethod;
}
