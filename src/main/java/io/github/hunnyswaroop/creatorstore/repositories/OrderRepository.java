package io.github.hunnyswaroop.creatorstore.repositories;

import io.github.hunnyswaroop.creatorstore.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
