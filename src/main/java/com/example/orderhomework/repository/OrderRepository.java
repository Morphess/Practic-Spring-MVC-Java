package com.example.orderhomework.repository;

import com.example.orderhomework.model.Order;
import com.example.orderhomework.model.Product;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {

    private final Map<Long, Order> orders = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public OrderRepository() {
        addOrder(new Order(
                null,
                null,
                null,
                List.of(
                        new Product(1L, "Laptop", new BigDecimal("25000.00")),
                        new Product(2L, "Mouse", new BigDecimal("650.00"))
                )
        ));

        addOrder(new Order(
                null,
                null,
                null,
                List.of(
                        new Product(3L, "Monitor", new BigDecimal("7800.00")),
                        new Product(4L, "Keyboard", new BigDecimal("1200.00"))
                )
        ));
    }

    public Optional<Order> getOrderById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public Order addOrder(Order order) {
        Long id = idGenerator.getAndIncrement();

        order.setId(id);
        order.setCreationDate(LocalDateTime.now());

        if (order.getProducts() == null) {
            order.setProducts(new ArrayList<>());
        }
        order.setTotalCost(calculateTotalCost(order.getProducts()));
        orders.put(id, order);

        return order;
    }

    private BigDecimal calculateTotalCost(List<Product> products) {

        return products.stream()
                .map(Product::getCost)
                .filter(cost -> cost != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
