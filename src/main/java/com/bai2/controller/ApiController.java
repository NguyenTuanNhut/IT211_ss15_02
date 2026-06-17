package com.bai2.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {

    @PostMapping("/auth/register")
    public String register() {
        return "Register Success";
    }

    @PostMapping("/auth/login")
    public String login() {
        return "Login Success";
    }

    @GetMapping("/customers")
    public String customers() {
        return "Customer List";
    }

    @GetMapping("/orders")
    public String orders() {
        return "Order List";
    }
}
