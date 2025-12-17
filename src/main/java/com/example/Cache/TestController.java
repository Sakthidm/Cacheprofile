package com.example.Cache;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Value("${app.env}")
    private String env;

    @GetMapping("/check")
    public String check() {
        return "Running in " + env + " profile";
    }
}

