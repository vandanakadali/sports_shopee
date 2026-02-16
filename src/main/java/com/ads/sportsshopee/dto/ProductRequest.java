package com.ads.sportsshopee.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {
    private String productName;
    private String category;
    private Double mrp;
    private Double priceAfterDiscount;
    private Integer quantity;
    private Boolean inStock;
    private LocalDate estimatedDelivery;
}
