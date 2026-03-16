package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class MainController {
    @GetMapping("path")
    public String getMethodName() {
        return "index";
    }
    @GetMapping("path1")
    public String getMethodAbout() {
        return "about";
    }
    @GetMapping("clock")
    public String getMethodRetro() {
        return "retro";
    }
    
    
}
