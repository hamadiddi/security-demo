package com.hamadiddi.securitydemo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
// import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HomeController {

    // @GetMapping("/")
    // public String home(Model model, @AuthenticationPrincipal OAuth2User principal) {
    //     if (principal != null) {
    //         model.addAttribute("name", principal.getAttribute("name"));
    //     }
    //     return "home";
    // }

    // @GetMapping("/login")
    // public String login() {
    //     return "login";
    // }

    @GetMapping("/")
    public String greet(HttpServletRequest request) {
        return "Hello Vovo, " + request.getSession().getId();
    }
}