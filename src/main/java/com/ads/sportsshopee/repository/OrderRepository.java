package com.ads.sportsshopee.repository;

import com.ads.sportsshopee.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query(value = "SELECT COUNT(*) FROM orders o WHERE o.customer_id = :customerId", nativeQuery = true)
    Integer countOrdersByCustomer(@Param("customerId") Long customerId);
}
