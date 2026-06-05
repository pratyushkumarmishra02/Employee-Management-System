package jagat.dev.employeemanagementsystem.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jagat.dev.employeemanagementsystem.DTO.LeaveRequestDto;
import jagat.dev.employeemanagementsystem.DTO.LeaveResponse;
import jagat.dev.employeemanagementsystem.enums.LeaveStatus;
import jagat.dev.employeemanagementsystem.services.LeaveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
@Tag(name = "Leave Management", description = "APIs for employee leave requests")
@SecurityRequirement(name = "bearerAuth")
public class LeaveController {

    private final LeaveService leaveService;

    @Operation(summary = "Apply for leave", description = "Create a new leave request")
    @PostMapping
    public ResponseEntity<LeaveResponse> apply(@Valid @RequestBody LeaveRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leaveService.apply(request));
    }

    @Operation(summary = "Approve leave request", description = "Approve a pending leave request")
    @PatchMapping("/{leaveId}/approve")
    public ResponseEntity<LeaveResponse> approve(@PathVariable String leaveId) {
        return ResponseEntity.ok(leaveService.approve(leaveId));
    }

    @Operation(summary = "Reject leave request", description = "Reject a pending leave request")
    @PatchMapping("/{leaveId}/reject")
    public ResponseEntity<LeaveResponse> reject(@PathVariable String leaveId) {
        return ResponseEntity.ok(leaveService.reject(leaveId));
    }

    @Operation(summary = "Get leaves by employee id", description = "Fetch all leave requests for one employee")
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveResponse>> getByEmployee(@PathVariable String employeeId) {
        return ResponseEntity.ok(leaveService.getByEmployee(employeeId));
    }

    @Operation(summary = "Get leaves by status", description = "Fetch leave requests filtered by status")
    @GetMapping
    public ResponseEntity<List<LeaveResponse>> getByStatus(@RequestParam LeaveStatus status) {
        return ResponseEntity.ok(leaveService.getByStatus(status));
    }
}