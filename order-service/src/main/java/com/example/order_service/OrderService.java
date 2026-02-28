package com.example.order_service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserServiceClient userServiceClient;
    private final ProductServiceClient productServiceClient;
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order createOrder(Order order) {
        // Проверяем существование пользователя или товара через UserService и ProductService
        UserDTO user = userServiceClient.getUserById(order.getUserId());
        ProductDTO product = productServiceClient.getProductById(order.getProductId());
        if (user == null || product == null) {
            throw new RuntimeException("User or product not found");
        }
        // Дополнительно можно установить дату заказа
        order.setOrderDate(java.time.LocalDateTime.now());
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order orderDetails) {
        Order order = getOrderById(id);
        order.setDescription(orderDetails.getDescription());
        order.setAmount(orderDetails.getAmount());
        // userId не обновляем, но можно при необходимости
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
