package com.springboot.order_service.repository;

import com.springboot.order_service.entity.Order;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE orders RESTART IDENTITY CASCADE", nativeQuery = true)
    void truncateOrders();
}
