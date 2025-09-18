package com.example.demo.controller;

import com.example.demo.models.LibUser;
import com.example.demo.models.LoginRequest;
import com.example.demo.models.RegisterRequest;
import com.example.demo.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
  private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest)
    {
        if(this.userService.login(loginRequest.getUserName(),loginRequest.getPassWord()))
        {
            return ResponseEntity.ok("Loign successful");
        }
        else
            return ResponseEntity.badRequest().body("enter correct credentials");
    }

    @PostMapping("/register")   //http://localhost:8084/register
    public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest)
    {
        LibUser libUser=userService.register(registerRequest.getUserName(),registerRequest.getPassWord());

        if(libUser==null)
        {
            return ResponseEntity.badRequest().body("user credentials already exists");
        }
        return  ResponseEntity.ok("Registered successfully");

    }


}
