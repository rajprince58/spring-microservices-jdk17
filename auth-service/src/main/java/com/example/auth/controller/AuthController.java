package com.example.auth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

  @PostMapping("/login")
  public String login(@RequestBody Credentials creds) {
    // Demo stub: return a fake JWT (replace with real implementation)
    return "demo.jwt.token";
  }

  static class Credentials {
    public String username;
    public String password;
  }
}
