package com.ecommerce.app.controller;

import com.ecommerce.app.dto.CartItemRequest;
import com.ecommerce.app.model.CartItem;
import com.ecommerce.app.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    @Autowired
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId,
                                            @RequestBody CartItemRequest request) {
        // Logic to add an item to the cart
        if (!cartService.addToCart(userId, request)) {
            return ResponseEntity.badRequest().body("Product Out of Stock or User Not Found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Item added to cart successfully");

    }
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> RemoveFromCart(@RequestHeader("X-User-ID") String userId,
                                            @PathVariable Long productId) {

        // Logic to remove an item from the cart
        boolean deleted = cartService.removeFromCart(userId, productId);
        return deleted ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();

    }
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getAllCartItems(@RequestHeader("X-USER-ID") String userId) {
        return ResponseEntity.ok(cartService.getItemFromCart(userId));

    }
}
