package com.usman.prod_ready_features.prod_ready_features.controller;

import com.usman.prod_ready_features.prod_ready_features.dto.LoginDto;
import com.usman.prod_ready_features.prod_ready_features.dto.SignUpDto;
import com.usman.prod_ready_features.prod_ready_features.dto.UserDto;
import com.usman.prod_ready_features.prod_ready_features.services.UserService;
import com.usman.prod_ready_features.prod_ready_features.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private SecurityFilterChain securityFilterChain;
    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(@RequestBody SignUpDto signUpDto) {
        UserDto userDto = userService.signUp(signUpDto);
        return ResponseEntity.ok(userDto);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto) {
        String token = authService.login(loginDto);
        return ResponseEntity.ok(token);
    }
}
