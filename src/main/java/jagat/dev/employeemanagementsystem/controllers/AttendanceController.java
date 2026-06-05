package jagat.dev.employeemanagementsystem.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jagat.dev.employeemanagementsystem.DTO.AttendanceCheckInRequest;
import jagat.dev.employeemanagementsystem.DTO.AttendanceCheckOutRequest;
import jagat.dev.employeemanagementsystem.DTO.AttendanceResponse;
import jagat.dev.employeemanagementsystem.services.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@Tag(name = "Attendance Management", description = "APIs for employee attendance")
@SecurityRequirement(name = "bearerAuth")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @Operation(summary = "Employee check-in", description = "Marks employee present for today")
    @PostMapping("/check-in")
    public ResponseEntity<AttendanceResponse> checkIn(@Valid @RequestBody AttendanceCheckInRequest request) {
        return ResponseEntity.ok(attendanceService.checkIn(request.getEmployeeId()));
    }

    @Operation(summary = "Employee check-out", description = "Marks employee check-out for today")
    @PostMapping("/check-out")
    public ResponseEntity<AttendanceResponse> checkOut(@Valid @RequestBody AttendanceCheckOutRequest request) {
        return ResponseEntity.ok(attendanceService.checkOut(request.getEmployeeId()));
    }

    @Operation(summary = "Get attendance by employee id", description = "Fetch all attendance records for one employee")
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AttendanceResponse>> getByEmployee(@PathVariable String employeeId) {
        return ResponseEntity.ok(attendanceService.getByEmployee(employeeId));
    }

    @Operation(summary = "Get attendance by date", description = "Fetch attendance records for a given date")
    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getByDate(@RequestParam LocalDate date) {
        return ResponseEntity.ok(attendanceService.getByDate(date));
    }
}
