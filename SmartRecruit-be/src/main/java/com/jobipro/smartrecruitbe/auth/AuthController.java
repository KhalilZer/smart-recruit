package com.jobipro.smartrecruitbe.auth;

import com.jobipro.smartrecruitbe.auth.dtos.LoginRequestDto;
import com.jobipro.smartrecruitbe.auth.dtos.RegisterRequestDto;
import com.jobipro.smartrecruitbe.auth.dtos.ResponseAuth;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("register")
    public ResponseEntity<ResponseAuth> register(@RequestBody @Valid RegisterRequestDto registerRequestDto){
        return ResponseEntity.status(201).body(
                authService.register(registerRequestDto)
        );
    }

    @PostMapping("login")
    public ResponseEntity<ResponseAuth> login(@RequestBody @Valid LoginRequestDto loginRequestDto){
        return ResponseEntity.status(200).body(
                authService.login(loginRequestDto)
        );
    }
}
