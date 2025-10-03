package com.statistics_backend.service.user;

import com.statistics_backend.model.User;

import java.util.List;

public interface UserService {
    User findByEmail(String email);

    List<User> getAllRegularUsers();
}
