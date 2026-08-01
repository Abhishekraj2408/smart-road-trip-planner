package com.abhishek.smart_roadtripplanner.controller;

import com.abhishek.smart_roadtripplanner.entity.User;
import com.abhishek.smart_roadtripplanner.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        return userService.registerUser(user);

    }
}
