package com.example.tanmayspring;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class Hello{
    @GetMapping("/")
    public String hello(){
        return "This is the first line";
    }
    @GetMapping("/profile")
    public String profile(){
        return "this is the profile section";
    }
    @GetMapping("/profile/name")
    public String name(){
        return "My name is tanmay agrawal";
    }
    @GetMapping("/profile/settings")
    public String settings(){
        return "this is the settings section";
    }
}