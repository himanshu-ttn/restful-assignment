package com.tttn.restful.service;

import com.tttn.restful.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final Map<Long, User> users = new HashMap<>();

    public User save(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public User getById(Long id) {
        return users.get(id);
    }

    public void delete(Long id) {
        users.remove(id);
    }
}
