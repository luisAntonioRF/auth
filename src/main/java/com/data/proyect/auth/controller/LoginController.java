package com.data.proyect.auth.controller;

import com.data.proyect.auth.dto.LoginRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @GetMapping("/index")
    public void login() {
        System.out.println("request received: ");
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrf(CsrfToken csrfToken) {
       return csrfToken;
    }

    @PostMapping("/public")
    public String publico(@RequestBody  LoginRequest loginRequest) {
        return "publico";
    }

}
