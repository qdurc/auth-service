package com.bank.entity;

import java.util.List;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import io.quarkus.mongodb.panache.common.MongoEntity;

@MongoEntity(collection = "users")
public class User extends PanacheMongoEntity {

    public String username;
    public String password;
    public List<String> roles;
    public boolean isActive;

}
