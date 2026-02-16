package com.ads.sportsshopee.repository;

import com.ads.sportsshopee.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
