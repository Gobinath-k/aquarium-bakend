package com.rdmax.service;

import com.rdmax.dto.OrderRequest;
import com.rdmax.entity.Order;
import com.rdmax.entity.OrderItem;
import com.rdmax.entity.Product;
import com.rdmax.repository.OrderRepository;
import com.rdmax.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    private static final BigDecimal DELIVERY_THRESHOLD = new BigDecimal("999");
    private static final BigDecimal DELIVERY_CHARGE   = new BigDecimal("99");

    @Transactional
    public Order placeOrder(OrderRequest request) {
        List<OrderItem> items = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderRequest.OrderItemRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemReq.getProductId()));

            BigDecimal lineTotal = product.getPrice().multiply(new BigDecimal(itemReq.getQuantity()));
            subtotal = subtotal.add(lineTotal);

            OrderItem item = OrderItem.builder()
                    .product(product)
                    .productName(product.getName())
                    .unitPrice(product.getPrice())
                    .quantity(itemReq.getQuantity())
                    .lineTotal(lineTotal)
                    .build();
            items.add(item);
        }

        BigDecimal deliveryCharge = subtotal.compareTo(DELIVERY_THRESHOLD) >= 0
                ? BigDecimal.ZERO : DELIVERY_CHARGE;

        BigDecimal totalAmount = subtotal.add(deliveryCharge);

        Order order = Order.builder()
                .customerName(request.getCustomerName())
                .customerPhone(request.getCustomerPhone())
                .customerAddress(request.getCustomerAddress())
                .promoCode(request.getPromoCode())
                .totalAmount(totalAmount)
                .deliveryCharge(deliveryCharge)
                .status(Order.OrderStatus.PENDING)
                .build();

        // Link items to order
        order = orderRepository.save(order);
        for (OrderItem item : items) {
            item.setOrder(order);
        }
        order.setItems(items);
        order = orderRepository.save(order);

        return order;
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByPlacedAtDesc();
    }

    public List<Order> getOrdersByPhone(String phone) {
        return orderRepository.findByCustomerPhone(phone);
    }

    @Transactional
    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + id));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
