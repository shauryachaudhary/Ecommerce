package com.ecommerce.app.service;

import com.ecommerce.app.dto.AddressDTO;
import com.ecommerce.app.dto.UserRequest;
import com.ecommerce.app.model.Address;
import com.ecommerce.app.model.User;
import com.ecommerce.app.repository.UserRepository;

import com.ecommerce.app.dto.UserResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> fetchAllUser() {

        return userRepository.findAll().stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }


        // This method fetches all users from the repository
        // and converts each User entity to UserResponse DTO
        // It returns a list of UserResponse objects
    public Optional<UserResponse> fetchUserById(long id) {
        return userRepository.findById(id).
                map(this::convertToUserResponse);
        // This method fetches a user by ID and converts it to UserResponse
        // If the user is not found, it returns an empty Optional
        // If the user is found, it returns an Optional containing the UserResponse
    }

    public void addUser(UserRequest userRequest) {
        User user = new User();
        updateUserFromRequest(user, userRequest);
        userRepository.save(user);
    }

    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());

        // Assuming AddressDTO is a DTO for Address
        if (userRequest.getAddress() != null) {
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setState(userRequest.getAddress().getState());
            address.setZipCode(userRequest.getAddress().getZipCode());
            user.setAddress(address);


        }
    }

    public boolean updateUser(Long id, UserRequest updateUserRequest) {
        return userRepository.findById(id)
                .map(existingUser    -> {
                    updateUserFromRequest(existingUser, updateUserRequest);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    // This method converts a User entity to a UserResponse DTO
    // It creates a new UserResponse object and sets its fields based on the User entity
    // It assumes that UserResponse has fields matching those in User
    // The method also handles the conversion of the Address entity to AddressDTO if needed
    private UserResponse convertToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(String.valueOf(user.getFirstName()));
        response.setLastName(String.valueOf(user.getLastName()));
        response.setEmail(String.valueOf(user.getEmail()));
        response.setPhone(String.valueOf(user.getPhone()));
        response.setRole(user.getRole());
        // Assuming AddressDTO is a DTO for Address
        // response.setAddress(convertToAddressDTO(user.getAddress()));
        if(user.getAddress() != null) {
            AddressDTO addressdto = new AddressDTO();
            addressdto.setStreet(user.getAddress().getStreet());
            addressdto.setCity(user.getAddress().getCity());
            addressdto.setState(user.getAddress().getState());
            addressdto.setZipCode(user.getAddress().getZipCode());
            addressdto.setCountry(user.getAddress().getCountry());
            response.setAddress(addressdto);
        }
        return response;
    }
}
