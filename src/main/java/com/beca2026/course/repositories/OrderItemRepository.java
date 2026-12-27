package com.beca2026.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.beca2026.course.entities.OrderItem;
import com.beca2026.course.entities.pk.OrderItemPk;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPk> {
}