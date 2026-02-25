package ru.netology.orderService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.netology.orderService.models.Order;
import ru.netology.orderService.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.getAllOrders();
    }

    public List<Order> getOderByUserId(int userId) {
        return orderRepository.getOrderByUserId(userId);
    }

    public Optional<Order> getOrderById(int orderId) {
        return orderRepository.getOrderByOrderId(orderId);
    }
}
