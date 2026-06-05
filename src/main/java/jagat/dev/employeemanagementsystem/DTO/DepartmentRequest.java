package jagat.dev.employeemanagementsystem.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "DepartmentRequest", description = "Payload used to create or update a department")
public class DepartmentRequest {

    @NotBlank
    @Schema(example = "Engineering")
    private String name;

    @Schema(example = "Handles product development and engineering work")
    private String description;
}