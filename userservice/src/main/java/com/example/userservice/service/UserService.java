package com.example.userservice.service;

import com.example.userservice.dto.UserDto;
import com.example.userservice.exception.UserNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final Map<Long, UserDto> users = new HashMap<>();

    public UserService() {
        // sample in-memory data
        users.put(1L, new UserDto(1L, "Alice Johnson", "alice@example.com", "Gold"));
        users.put(2L, new UserDto(2L, "Geet Bhute", "geet.bhute@ucdconnect.ie", "Silver"));
        users.put(3L, new UserDto(3L, "Shruti Kakde", "shruti@example.ie", "Bronze"));
    }

    public UserDto getUserById(Long id) {
        if (!users.containsKey(id)) {
            throw new UserNotFoundException("User with id " + id + " not found");
        }
        return users.get(id);
    }
}
