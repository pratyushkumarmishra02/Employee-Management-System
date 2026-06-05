package jagat.dev.employeemanagementsystem.services;

import jagat.dev.employeemanagementsystem.DTO.LeaveRequestDto;
import jagat.dev.employeemanagementsystem.DTO.LeaveResponse;
import jagat.dev.employeemanagementsystem.entity.LeaveRequest;
import jagat.dev.employeemanagementsystem.enums.LeaveStatus;

import java.util.List;

public interface LeaveService {
    LeaveResponse apply(LeaveRequestDto request);
    List<LeaveResponse> getByEmployee(String employeeId);
    LeaveResponse approve(String leaveId);
    LeaveResponse reject(String leaveId);
    List<LeaveResponse> getByStatus(LeaveStatus status);
}