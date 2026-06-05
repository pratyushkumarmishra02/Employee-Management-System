package jagat.dev.employeemanagementsystem.entity;

import jagat.dev.employeemanagementsystem.enums.LeaveStatus;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "leave_requests")
public class LeaveRequest {
    @Id
    private ObjectId id;

    private String employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private LeaveStatus status;
    private Instant appliedAt;
    private Instant reviewedAt;

}