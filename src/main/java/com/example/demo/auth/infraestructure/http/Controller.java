package com.example.demo.auth.infraestructure.http;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class Controller {

    @GetMapping
    public String index(@AuthenticationPrincipal UserDetails user) {
        return "Hello World!" + user.getUsername();
    }

    @GetMapping("/index2")
    @PreAuthorize("hasRole('ADMIN')")
    public String index2(@AuthenticationPrincipal UserDetails user) {
        return "Hello World!" + user.getUsername();
    }
}
