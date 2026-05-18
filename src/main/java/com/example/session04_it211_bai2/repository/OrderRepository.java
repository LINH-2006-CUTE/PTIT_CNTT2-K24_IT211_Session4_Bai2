package com.example.session04_it211_bai2.repository;
import com.example.session04_it211_bai2.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}