package com.devnet.jacoobstudio.controller;

import com.devnet.jacoobstudio.model.User;
import com.devnet.jacoobstudio.repository.UserRepository;
import com.devnet.jacoobstudio.request.RegisterRequest;
import com.devnet.jacoobstudio.response.AuthResponse;
import com.devnet.jacoobstudio.service.authService.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final AuthService authService;
    private final RegisterRequest registerRequest;


 @PostMapping("/register")
 public ResponseEntity<AuthResponse> registerUser(@RequestBody RegisterRequest registerRequest){
   return ResponseEntity.ok(authService.register(registerRequest));
 }




}
