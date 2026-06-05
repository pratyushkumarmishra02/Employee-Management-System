package jagat.dev.employeemanagementsystem.services;

import jagat.dev.employeemanagementsystem.DTO.AttendanceResponse;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {
    AttendanceResponse checkIn(String employeeId);
    AttendanceResponse checkOut(String employeeId);
    List<AttendanceResponse> getByEmployee(String employeeId);
    List<AttendanceResponse> getByDate(LocalDate date);
}