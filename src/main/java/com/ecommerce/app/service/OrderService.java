package com.ecommerce.app.service;

import com.ecommerce.app.dto.OrderItemDTO;
import com.ecommerce.app.dto.OrderResponse;
import com.ecommerce.app.model.*;
import com.ecommerce.app.repository.OrderRepository;
import com.ecommerce.app.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor

public class OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    public Optional<OrderResponse> createOrder(String userId) {
        List<CartItem> cartItems = cartService.getItemFromCart(userId);
        if(cartItems == null || cartItems.isEmpty()){
            return Optional.empty();
        }
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if(userOpt.isEmpty()){
            return Optional.empty();
        }
        User user = userOpt.get();
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);  // initialize as ZERO and adding value.

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> new OrderItem(null
                        ,item.getProduct()
                        ,item.getQuantity()
                        ,item.getPrice()
                        ,order))
                .toList();
        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);
        //Clear the cart
        cartService.clearCart(userId);
        return Optional.of(mapToOrderResoponse(savedOrder));




    }

    private OrderResponse mapToOrderResoponse(Order savedOrder) {

        return new OrderResponse(
                savedOrder.getId(),
                savedOrder.getTotalAmount(),
                savedOrder.getStatus(),
                savedOrder.getItems().stream().map(items -> new OrderItemDTO(
                        items.getId(),
                        items.getProduct().getId(),
                        items.getQuantity(),
                        items.getPrice(),
                        items.getPrice().multiply(new BigDecimal(items.getQuantity()))

                )).toList(),
                savedOrder.getCreatedAt(),
                savedOrder.getUpdatedAt()
                );
    }
}
