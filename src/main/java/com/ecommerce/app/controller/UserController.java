package com.ecommerce.app.controller;

import com.ecommerce.app.dto.UserRequest;
import com.ecommerce.app.dto.UserResponse;
import com.ecommerce.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return new ResponseEntity<>(userService.fetchAllUser(),
                                        HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable long id) {

        return userService.fetchUserById(id)
                .map(ResponseEntity::ok).
                orElse(ResponseEntity.notFound().build());
    }



    @PostMapping
    public ResponseEntity<String> CreateUsers(@RequestBody UserRequest userRequest) {
        userService.addUser(userRequest);
        return ResponseEntity.ok("User is added");
    }

    @PutMapping("/{id}")
    // This method is used to update an existing user
    // It takes a User object as input and updates the user list
    // It returns a response entity with a message indicating the user is updated
    public ResponseEntity<String> UpdateUser(@PathVariable Long id, @RequestBody UserRequest updatedUserRequest) {
        boolean updateStatus =  userService.updateUser(id, updatedUserRequest);
        if(updateStatus)
            return ResponseEntity.ok("User is updated");

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

    }


}
