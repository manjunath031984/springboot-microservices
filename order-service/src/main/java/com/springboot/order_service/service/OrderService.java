package com.springboot.order_service.service;


import com.springboot.order_service.entity.Order;
import com.springboot.order_service.exception.ResourceNotFoundException;
import com.springboot.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id " + id));
    }

    public Order createOrder(Order order) {
        return repository.save(order);
    }

    public List<Order> createOrders(List<Order> orders) {
        return repository.saveAll(orders);
    }

    public Order updateOrder(Long id, Order order) {

        Order existing = getOrderById(id);

        existing.setUserId(order.getUserId());
        existing.setProductId(order.getProductId());
        existing.setQuantity(order.getQuantity());
        existing.setTotalPrice(order.getTotalPrice());
        existing.setOrderStatus(order.getOrderStatus());

        return repository.save(existing);
    }

    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        repository.delete(order);
    }

    public void deleteOrders(List<Long> ids) {
        repository.deleteAllById(ids);
    }
    public void deleteAllOrders() {
        repository.truncateOrders();
    }
}
