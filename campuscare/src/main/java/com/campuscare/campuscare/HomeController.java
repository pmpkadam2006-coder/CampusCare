
package com.campuscare.campuscare;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/health")
    public String home() {
        return "Welcome to CampusCare! Application is running successfully.";
    }
}

