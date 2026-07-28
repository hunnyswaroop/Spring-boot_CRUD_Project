package io.github.hunnyswaroop.creatorstore.services;

import io.github.hunnyswaroop.creatorstore.dto.OrderItemRequest;
import io.github.hunnyswaroop.creatorstore.dto.OrderRequest;
import io.github.hunnyswaroop.creatorstore.entities.Order;
import io.github.hunnyswaroop.creatorstore.entities.OrderItem;
import io.github.hunnyswaroop.creatorstore.entities.Product;
import io.github.hunnyswaroop.creatorstore.repositories.OrderRepository;
import io.github.hunnyswaroop.creatorstore.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    // While Placing an Order We make sure, the request creates new record in the order table, linking to orderItems & update the stock in products table appropriately
    // Basically following ACID Properties of RDBMS, This Schedule must be Serializable. All SQL Statements Grouped together to form one transaction (Schedule).

    @Transactional
    public Order createOrder(@NonNull OrderRequest orderRequest) {

        BigDecimal totalPrice = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        Order order = new Order();

        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("CONFIRMED");

        for (OrderItemRequest itemRequest : orderRequest.getItems()) {

            Product product = productRepository.findById(itemRequest.getProductId()).orElseThrow(() -> new RuntimeException("Product not found with id " + itemRequest.getProductId()));

            //check the product stock
            if(product.getStockQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Out of stock");
            }

            //Calculate total price
            BigDecimal priceOfItem = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalPrice = totalPrice.add(priceOfItem);

            //update the product table with latest stock quantity
            product.setStockQuantity(product.getStockQuantity() - itemRequest.getQuantity());
            productRepository.save(product);

            //Builder pattern to make object
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }

        order.setTotalPrice(totalPrice);
        order.setOrderItems(orderItems);

        return orderRepository.save(order);
    }
}
