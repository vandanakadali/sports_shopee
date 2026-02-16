package com.ads.sportsshopee.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private String category;
    private String description;
    private String brand;
    private String color;
    private String size;
    private Double mrp;
    private Double priceAfterDiscount;
    private Integer quantity;
    private Boolean inStock;
    private LocalDate estimatedDelivery;
}
