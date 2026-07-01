package com.bank.mapper;

import com.bank.dto.UserResponse;
import com.bank.entity.User;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserMapper {

    public UserResponse toResponse(User user) {
        
        UserResponse userResponse = new UserResponse();

        userResponse.id = user.id;
        userResponse.username = user.username;
        userResponse.roles = user.roles;
        userResponse.isActive = user.isActive;
        
        return userResponse;

    }

}
