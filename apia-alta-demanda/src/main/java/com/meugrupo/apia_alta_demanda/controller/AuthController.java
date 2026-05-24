package com.seuprojeto.apialtademanda.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/teste")
    public String teste() {
        return "API funcionando!";
    }
}