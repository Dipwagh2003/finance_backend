package com.example.finance_backe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.finance_backe.dto.SignInDTO;
import com.example.finance_backe.dto.SignUpDTO;
import com.example.finance_backe.model.User;
import com.example.finance_backe.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping({"/login", "/signin"})
    public ResponseEntity<User> signIn(@RequestBody SignInDTO request) {
        return ResponseEntity.ok(service.signIn(request.getEmail(), request.getPassword()));
    }

    @PostMapping({"/signup", "/register"})
    public ResponseEntity<User> signUp(@RequestBody SignUpDTO request) {
        return ResponseEntity.ok(service.signUp(request));
    }
}