package com.security.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home(){
        return "Hello public world";
    }

    @GetMapping("/public/info")
    public String publicInfo(){
        return "This is public info";
    }

    @GetMapping("secret/info")
    public String secretInfo(){
        return "This is secret info";
    }
}
