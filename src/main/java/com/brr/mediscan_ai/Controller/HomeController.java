package com.brr.mediscan_ai.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/status","/health"})
public class HomeController {

    @GetMapping
    public String heathcheck() {
        return "Application is running";
    }

    @GetMapping("/firebase-test")
    public String test() {
        return "Firebase Loaded";
    }
}