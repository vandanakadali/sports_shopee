package com.ads.sportsshopee.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {
    private Long id;
    private String productName;
    private String category;
    private Double mrp;
    private Double priceAfterDiscount;
    private Integer quantity;
    private Boolean inStock;
    private LocalDate estimatedDelivery;
}
