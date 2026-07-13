package com.example.JWTAuthTask.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResponseController {
    @GetMapping("/page")
    public ResponseEntity<String> page(){
        return ResponseEntity.ok("All authenticated users can access this page.");
    }

    @GetMapping("admin/page")
    public ResponseEntity<String> authPage(){
        return ResponseEntity.ok("Only users with admin role can access this page.");
    }
}
