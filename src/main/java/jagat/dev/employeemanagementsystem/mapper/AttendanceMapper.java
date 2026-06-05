package jagat.dev.employeemanagementsystem.mapper;

import jagat.dev.employeemanagementsystem.DTO.AttendanceResponse;
import jagat.dev.employeemanagementsystem.entity.Attendance;
import org.springframework.stereotype.Component;

@Component
public class AttendanceMapper {

    public AttendanceResponse toResponse(Attendance attendance) {
        return AttendanceResponse.builder()
                .id(attendance.getId() != null ? attendance.getId().toHexString() : null)
                .employeeId(attendance.getEmployeeId() != null ? attendance.getEmployeeId().toHexString() : null)
                .date(attendance.getDate())
                .checkIn(attendance.getCheckIn())
                .checkOut(attendance.getCheckOut())
                .status(attendance.getStatus())
                .build();
    }
}