package com.food.moodtracker.controller;

import com.food.moodtracker.dto.LoginRequest;
import com.food.moodtracker.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {

        if ("admin".equals(loginRequest.userName()) &&
                "password".equals(loginRequest.password())) {
            return ResponseEntity.ok(jwtUtil.generateToken(loginRequest.userName()));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

    }
}
