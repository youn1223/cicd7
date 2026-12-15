package com.coffee.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class PageController {
    @GetMapping("/first")
    public String first() { return "first"; }

    @GetMapping("/second")
    public String second() { return "second"; }
}

