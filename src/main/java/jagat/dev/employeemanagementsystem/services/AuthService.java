package jagat.dev.employeemanagementsystem.services;

import jagat.dev.employeemanagementsystem.DTO.JwtAuthResponse;
import jagat.dev.employeemanagementsystem.DTO.LoginRequest;
import jagat.dev.employeemanagementsystem.DTO.SignupRequest;
import org.springframework.stereotype.Service;

public interface AuthService {
        String register(SignupRequest request);
        JwtAuthResponse login(LoginRequest request);
        void approveUser(String userId, String role);
}