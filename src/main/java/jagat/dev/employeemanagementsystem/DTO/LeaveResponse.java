package jagat.dev.employeemanagementsystem.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jagat.dev.employeemanagementsystem.enums.LeaveStatus;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "LeaveResponse", description = "Leave request details returned by the API")
public class LeaveResponse {

    private String id;
    private String employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private LeaveStatus status;
    private Instant appliedAt;
    private Instant reviewedAt;
}