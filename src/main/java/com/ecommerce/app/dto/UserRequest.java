package com.ecommerce.app.dto;


import com.ecommerce.app.model.User;
import lombok.Data;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AddressDTO address;


}
