package com.bank.repository;

import com.bank.entity.User;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserRepository implements PanacheMongoRepository<User> {
    
    public User findByUserName(String username) {
        return find("username", username.trim().toLowerCase()).firstResult();
    }

    public boolean existsByUserName(String username) {
        return findByUserName(username) != null;
    }

}
