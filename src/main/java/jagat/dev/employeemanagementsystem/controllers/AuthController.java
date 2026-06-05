package jagat.dev.employeemanagementsystem.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jagat.dev.employeemanagementsystem.DTO.JwtAuthResponse;
import jagat.dev.employeemanagementsystem.DTO.LoginRequest;
import jagat.dev.employeemanagementsystem.DTO.SignupRequest;
import jagat.dev.employeemanagementsystem.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "APIs for signup and login using JWT")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Register user")
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @Operation(summary = "Login user")
    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}