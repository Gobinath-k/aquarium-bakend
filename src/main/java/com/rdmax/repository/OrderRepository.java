package com.rdmax.repository;

import com.rdmax.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerPhone(String phone);
    List<Order> findByStatus(Order.OrderStatus status);
    List<Order> findAllByOrderByPlacedAtDesc();
}
