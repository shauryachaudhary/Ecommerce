package com.ecommerce.app.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data // This annotation is used to generate getters, setters, equals, hashCode, and toString methods automatically
@Entity(name= "User_Table")
@NoArgsConstructor
//@AllArgsConstructor

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // This annotation is used to auto-generate the ID for each user
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role = UserRole.GUEST; // Assuming UserRole is an enum or another entity representing the user's role


    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)//remove orphaned addresses
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;




}
