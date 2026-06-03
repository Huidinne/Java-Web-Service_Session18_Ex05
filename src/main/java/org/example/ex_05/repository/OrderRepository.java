package org.example.ex_05.repository;

import org.example.ex_05.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser_Id(Long userId);

    List<Order> findByCreatedDateBetween(LocalDateTime start, LocalDateTime end);
}
