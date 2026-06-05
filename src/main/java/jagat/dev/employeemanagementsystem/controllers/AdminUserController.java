package jagat.dev.employeemanagementsystem.controllers;

import jagat.dev.employeemanagementsystem.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AuthService authService;

    @PatchMapping("/{userId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> approveUser(
            @PathVariable String userId,
            @RequestParam String role
    ) {
        authService.approveUser(userId, role);
        return ResponseEntity.ok("User approved with role: " + role);
    }
}