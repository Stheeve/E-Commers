package com.ads.order.service;


import com.ads.order.dto.*;
import com.ads.order.exception.*;
import com.ads.order.model.*;
import com.ads.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderResponse createOrder(OrderRequest request) {
        validateCustomer(request.getCustomerId());

        for (OrderLineRequest line : request.getOrderLines()) {
            validateProductStock(line.getProductId(), line.getQuantity());
        }

        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        order.setOrderLines(
                request.getOrderLines().stream()
                        .map(l -> new OrderLine(null, l.getProductId(), l.getQuantity(), l.getPriceAtTimeOfOrder()))
                        .collect(Collectors.toList())
        );

        BigDecimal total = order.getOrderLines().stream()
                .map(l -> l.getPriceAtTimeOfOrder().multiply(BigDecimal.valueOf(l.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalAmount(total);

        Order saved = orderRepository.save(order);

        OrderResponse response = new OrderResponse();
        response.setOrderId(saved.getOrderId());
        response.setCustomerId(saved.getCustomerId());
        response.setOrderDate(saved.getOrderDate());
        response.setTotalAmount(saved.getTotalAmount());
        return response;
    }

    private void validateCustomer(Long customerId) {
        if (customerId == null || customerId == 0) {
            throw new CustomerNotFoundException("Cliente inválido o no encontrado");
        }
    }

    private void validateProductStock(Long productId, Integer quantity) {
        if (quantity > 5) {
            throw new InsufficientStockException("Stock insuficiente para producto " + productId);
        }
    }
}
