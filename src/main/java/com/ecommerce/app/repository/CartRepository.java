package com.ecommerce.app.repository;


import com.ecommerce.app.model.CartItem;
import com.ecommerce.app.model.Product;
import com.ecommerce.app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface CartRepository extends JpaRepository<CartItem,Long> {

    CartItem findByUserAndProduct(User user, Product product);


    void deleteByUserAndProduct(User user, Product product);


    List<CartItem> findByUserId(Long id);

    List<CartItem> findByUser(User user );

    void deleteByUser(User user);
}
