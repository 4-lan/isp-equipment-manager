package com.alansilva.isp_equipment_manager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthViewController {

    @GetMapping("/web/login")
    public String showLoginPage() {
        return "equipments/login";
    }

    @GetMapping("/web/register")
    public String showRegisterPage() {
        return "equipments/register";
    }
}