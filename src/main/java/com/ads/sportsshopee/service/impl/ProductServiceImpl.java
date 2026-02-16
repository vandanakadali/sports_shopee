package com.ads.sportsshopee.service.impl;

import com.ads.sportsshopee.dto.ProductRequest;
import com.ads.sportsshopee.dto.ProductResponse;
import com.ads.sportsshopee.entity.Product;
import com.ads.sportsshopee.mapper.ProductMapper;
import com.ads.sportsshopee.repository.ProductRepository;
import com.ads.sportsshopee.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    @Override
    public ProductResponse create(ProductRequest req) {
        Product p = mapper.toEntity(req);
        return mapper.toDto(repo.save(p));
    }

    @Override
    public ProductResponse update(Long id, ProductRequest req) {
        Product existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        mapper.updateFromDto(req, existing);
        return mapper.toDto(repo.save(existing));
    }

    @Override
    public ProductResponse getById(Long id) {
        return repo.findById(id).map(mapper::toDto).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<ProductResponse> getAll() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
