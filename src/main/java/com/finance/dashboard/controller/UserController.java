
package com.finance.dashboard.controller;

import com.finance.dashboard.entity.User;
import com.finance.dashboard.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service=service;
    }

    @PostMapping
    public User create(@RequestBody User u){
        return service.create(u);
    }

    @GetMapping
    public List<User> get(){
        return service.getAll();
    }
}
