package com.hamadiddi.securitydemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hamadiddi.securitydemo.model.Users;
import com.hamadiddi.securitydemo.service.UserService;

@RestController
public class UserController {

    @Autowired
    private UserService uService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        return uService.register(user);

    }

}
