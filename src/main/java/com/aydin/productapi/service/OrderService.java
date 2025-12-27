package com.aydin.productapi.service;

import com.aydin.productapi.model.Order;
import com.aydin.productapi.model.OrderItem;
import com.aydin.productapi.model.Payment;
import com.aydin.productapi.repository.OrderRepository;
import com.aydin.productapi.repository.OrderItemRepository;
import com.aydin.productapi.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByOrderDateDesc();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    @Transactional
    public Order createOrder(Order order) {
        order.setOrderDate(LocalDateTime.now());
        if (order.getStatus() == null) {
            order.setStatus(Order.OrderStatus.pending);
        }

        Order savedOrder = orderRepository.save(order);

        // Save order items if present
        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                item.setOrder(savedOrder);
                orderItemRepository.save(item);
            }
        }

        // Create payment record
        Payment payment = new Payment();
        payment.setOrderId(savedOrder.getId());
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(Payment.PaymentMethod.cash);
        payment.setPaymentStatus(Payment.PaymentStatus.pending);
        payment.setPaymentDate(LocalDateTime.now());
        paymentRepository.save(payment);

        return savedOrder;
    }

    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
