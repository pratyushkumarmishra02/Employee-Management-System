package jagat.dev.employeemanagementsystem.DTO;

import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtAuthResponse {
    private String token;
    private String type;
    private String username;
    private String email;
    private Set<String> roles;
}