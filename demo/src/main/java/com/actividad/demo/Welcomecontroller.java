package com.actividad.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Welcomecontroller {
    
    @GetMapping
    public String welcome() {
        return "Welcome";
    }


    @GetMapping("/test")
    public String test() {
        return "test";
    }


}
