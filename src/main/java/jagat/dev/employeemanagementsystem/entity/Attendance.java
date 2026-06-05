package jagat.dev.employeemanagementsystem.entity;

import jagat.dev.employeemanagementsystem.enums.AttendanceStatus;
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
@Document(collection = "attendance")
public class Attendance {
    @Id
    private ObjectId id;

    private ObjectId employeeId;
    private LocalDate date;
    private Instant checkIn;
    private Instant checkOut;
    private AttendanceStatus status;
}