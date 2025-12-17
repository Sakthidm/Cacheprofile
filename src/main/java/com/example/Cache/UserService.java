package com.example.Cache;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Cacheable(value = "users", key = "#id")
    public String getUserById(int id) {
        System.out.println("Fetching user from DB...");
        return "User ID : " + id;
    }
}

