package com.ads.sportsshopee.mapper;

import com.ads.sportsshopee.dto.ProductRequest;
import com.ads.sportsshopee.dto.ProductResponse;
import com.ads.sportsshopee.entity.Product;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-16T14:37:21+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.18 (Microsoft)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequest dto) {
        if ( dto == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.productName( dto.getProductName() );
        product.category( dto.getCategory() );
        product.mrp( dto.getMrp() );
        product.priceAfterDiscount( dto.getPriceAfterDiscount() );
        product.quantity( dto.getQuantity() );
        product.inStock( dto.getInStock() );
        product.estimatedDelivery( dto.getEstimatedDelivery() );

        return product.build();
    }

    @Override
    public ProductResponse toDto(Product entity) {
        if ( entity == null ) {
            return null;
        }

        ProductResponse.ProductResponseBuilder productResponse = ProductResponse.builder();

        productResponse.id( entity.getId() );
        productResponse.productName( entity.getProductName() );
        productResponse.category( entity.getCategory() );
        productResponse.mrp( entity.getMrp() );
        productResponse.priceAfterDiscount( entity.getPriceAfterDiscount() );
        productResponse.quantity( entity.getQuantity() );
        productResponse.inStock( entity.getInStock() );
        productResponse.estimatedDelivery( entity.getEstimatedDelivery() );

        return productResponse.build();
    }

    @Override
    public void updateFromDto(ProductRequest dto, Product entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getProductName() != null ) {
            entity.setProductName( dto.getProductName() );
        }
        if ( dto.getCategory() != null ) {
            entity.setCategory( dto.getCategory() );
        }
        if ( dto.getMrp() != null ) {
            entity.setMrp( dto.getMrp() );
        }
        if ( dto.getPriceAfterDiscount() != null ) {
            entity.setPriceAfterDiscount( dto.getPriceAfterDiscount() );
        }
        if ( dto.getQuantity() != null ) {
            entity.setQuantity( dto.getQuantity() );
        }
        if ( dto.getInStock() != null ) {
            entity.setInStock( dto.getInStock() );
        }
        if ( dto.getEstimatedDelivery() != null ) {
            entity.setEstimatedDelivery( dto.getEstimatedDelivery() );
        }
    }
}
