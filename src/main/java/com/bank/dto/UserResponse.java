package com.bank.dto;

import java.util.List;

import org.bson.types.ObjectId;

public class UserResponse {
    public ObjectId id;   
    public String username;
    public List<String> roles;
    public boolean isActive;
}
