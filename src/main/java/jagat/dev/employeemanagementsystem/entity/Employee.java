package jagat.dev.employeemanagementsystem.entity;

import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import jagat.dev.employeemanagementsystem.enums.EmploymentType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "employees")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    private ObjectId id;

    private String userId;

    @NotBlank
    @Indexed(unique = true)
    private String employeeId;

    private String managerId;

    @NotBlank
    private String fullName;

    @Email
    @Indexed(unique = true)
    private String email;

    private String phone;
    private String department;
    private String designation;
    private BigDecimal salary;
    private LocalDateTime dateOfJoining;
    private EmploymentStatus status;
    private EmploymentType employmentType;
    private String workLocation;
    private List<String> skills;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
