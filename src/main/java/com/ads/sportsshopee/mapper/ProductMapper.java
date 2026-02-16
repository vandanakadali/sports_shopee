package com.ads.sportsshopee.mapper;

import com.ads.sportsshopee.entity.Product;
import com.ads.sportsshopee.dto.ProductRequest;
import com.ads.sportsshopee.dto.ProductResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface    ProductMapper {
    Product toEntity(ProductRequest dto);
    ProductResponse toDto(Product entity);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto(ProductRequest dto, @MappingTarget Product entity);
}
