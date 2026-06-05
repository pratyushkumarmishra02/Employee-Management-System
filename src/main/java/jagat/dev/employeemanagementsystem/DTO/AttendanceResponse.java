package jagat.dev.employeemanagementsystem.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jagat.dev.employeemanagementsystem.enums.AttendanceStatus;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "AttendanceResponse", description = "Attendance details returned by the API")
public class AttendanceResponse {

    private String id;
    private String employeeId;
    private LocalDate date;
    private Instant checkIn;
    private Instant checkOut;
    private AttendanceStatus status;
}