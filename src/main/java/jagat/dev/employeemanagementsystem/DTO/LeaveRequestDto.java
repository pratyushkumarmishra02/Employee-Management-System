package jagat.dev.employeemanagementsystem.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "LeaveRequestDto", description = "Payload used to apply for leave")
public class LeaveRequestDto {

    @NotBlank
    @Schema(example = "EMP001", description = "Employee ID")
    private String employeeId;

    @NotNull
    @FutureOrPresent
    @Schema(example = "2026-05-20")
    private LocalDate startDate;

    @NotNull
    @FutureOrPresent
    @Schema(example = "2026-05-22")
    private LocalDate endDate;

    @NotBlank
    @Schema(example = "Medical leave")
    private String reason;
}