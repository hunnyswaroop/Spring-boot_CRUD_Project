package io.github.hunnyswaroop.creatorstore.repositories;

import io.github.hunnyswaroop.creatorstore.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
