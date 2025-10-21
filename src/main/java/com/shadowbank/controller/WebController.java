package com.shadowbank.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("title", "ShadowBank Dashboard");
        return "index"; // src/main/resources/templates/index.html
    }
}

