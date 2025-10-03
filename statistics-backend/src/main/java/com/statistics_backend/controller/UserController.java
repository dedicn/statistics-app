package com.statistics_backend.controller;

import com.statistics_backend.model.User;
import com.statistics_backend.service.user.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/regular")
    public List<User> getAllRegularUsers() {
        return userService.getAllRegularUsers();
    }
}
