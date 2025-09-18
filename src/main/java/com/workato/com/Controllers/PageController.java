package com.workato.com.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String showForm() {
        return "job-form";  // ✔️ Thymeleaf auto adds .html
    }
}