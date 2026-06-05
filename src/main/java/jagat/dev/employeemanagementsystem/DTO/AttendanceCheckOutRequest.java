package jagat.dev.employeemanagementsystem.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "AttendanceCheckOutRequest", description = "Payload to check out an employee")
public class AttendanceCheckOutRequest {

    @NotBlank
    @Schema(example = "6828b9136e4c2f5fd0ab1234", description = "Employee ObjectId")
    private String employeeId;
}