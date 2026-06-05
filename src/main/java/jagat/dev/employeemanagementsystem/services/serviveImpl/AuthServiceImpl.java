package jagat.dev.employeemanagementsystem.services.serviveImpl;

import jagat.dev.employeemanagementsystem.DTO.JwtAuthResponse;
import jagat.dev.employeemanagementsystem.DTO.LoginRequest;
import jagat.dev.employeemanagementsystem.DTO.SignupRequest;
import jagat.dev.employeemanagementsystem.entity.User;
import jagat.dev.employeemanagementsystem.exceptions.DuplicateResourceException;
import jagat.dev.employeemanagementsystem.exceptions.ResourceNotFoundException;
import jagat.dev.employeemanagementsystem.jwt.JwtService;
import jagat.dev.employeemanagementsystem.repositories.UserRepository;
import jagat.dev.employeemanagementsystem.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public void approveUser(String userId, String role) {
        User user = userRepository.findById(new ObjectId(userId))
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setRoles(Set.of(role));
        userRepository.save(user);
    }

    @Override
    public String register(SignupRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already in use");
        }

        Set<String> roles = Set.of("PENDING");

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(roles)
                .build();

        userRepository.save(user);
        return "User registered successfully";
    }

    @Override
    public JwtAuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();

        String token = jwtService.generateToken(userDetails);

        return JwtAuthResponse.builder()
                .token(token)
                .type("Bearer")
                .username(user.getUsername())
                .email(user.getEmail())
                .roles(user.getRoles())
                .build();
    }
}
