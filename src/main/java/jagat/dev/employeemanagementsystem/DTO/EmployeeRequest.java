package jagat.dev.employeemanagementsystem.DTO;

import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EmployeeRequest {
    private String employeeId;
    private String managerId;
    private String fullName;
    private String email;
    private String phone;
    private String department;
    private String designation;
    private BigDecimal salary;
    private LocalDateTime dateOfJoining;
    private EmploymentStatus status;
}