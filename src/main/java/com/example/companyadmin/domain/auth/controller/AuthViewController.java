package com.example.companyadmin.domain.auth.controller;

import com.example.companyadmin.domain.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthViewController {

    private final AuthService authService;

    //로그인
    @GetMapping("/login")
    public String loginJsp(Model model) {
        return "login/login";
    }
}
