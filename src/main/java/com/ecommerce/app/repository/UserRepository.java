package com.ecommerce.app.repository;

import com.ecommerce.app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{

    // This interface extends JpaRepository to provide CRUD operations for User entity
    // It will automatically generate methods for basic CRUD operations
    // You can add custom query methods if needed


}