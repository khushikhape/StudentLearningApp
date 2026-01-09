package com.project.StudentLearningApp.controller;

import com.project.StudentLearningApp.dto.LoginRequest;
import com.project.StudentLearningApp.dto.PasswordUpdateRequest;
import com.project.StudentLearningApp.entity.Users;
import com.project.StudentLearningApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;




    // register //
    @PostMapping(value = "/register", produces = MediaType.APPLICATION_JSON_VALUE)
    public String register(@RequestBody Users user) {
        return userService.registerUser(user);
    }

    // login//
    @PostMapping(value = "/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> userDetails = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
        return ResponseEntity.ok(userDetails);
    }

    // update password
    @PutMapping("/update-password")
    public String updatePassword(@RequestBody PasswordUpdateRequest reuqest) {
        return userService.updatePassword(reuqest);
    }

}

