package com.ads.sportsshopee.service;

import com.ads.sportsshopee.dto.ProductRequest;
import com.ads.sportsshopee.dto.ProductResponse;
import java.util.List;

public interface ProductService {
    ProductResponse create(ProductRequest req);
    ProductResponse update(Long id, ProductRequest req);
    ProductResponse getById(Long id);
    List<ProductResponse> getAll();
    void delete(Long id);
}
