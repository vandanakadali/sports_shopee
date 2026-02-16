package com.ads.sportsshopee.repository;

import com.ads.sportsshopee.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, Long> {
}
