package jagat.dev.employeemanagementsystem.services.serviveImpl;

import jagat.dev.employeemanagementsystem.DTO.LeaveRequestDto;
import jagat.dev.employeemanagementsystem.DTO.LeaveResponse;
import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.entity.LeaveRequest;
import jagat.dev.employeemanagementsystem.enums.LeaveStatus;
import jagat.dev.employeemanagementsystem.exceptions.ResourceNotFoundException;
import jagat.dev.employeemanagementsystem.mapper.LeaveMapper;
import jagat.dev.employeemanagementsystem.repositories.EmployeeRepository;
import jagat.dev.employeemanagementsystem.repositories.LeaveRepository;
import jagat.dev.employeemanagementsystem.services.LeaveService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveMapper leaveMapper;

    @Override
    public LeaveResponse apply(LeaveRequestDto request) {

        Employee employee = employeeRepository.findByEmployeeId(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + request.getEmployeeId()));

        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }

        LeaveRequest leaveRequest = leaveMapper.toEntity(request);
        leaveRequest.setStatus(LeaveStatus.PENDING);
        leaveRequest.setAppliedAt(Instant.now());
        leaveRequest.setEmployeeId(employee.getEmployeeId());

        return leaveMapper.toResponse(leaveRepository.save(leaveRequest));
    }

    @Override
    public LeaveResponse approve(String leaveId) {
        LeaveRequest leaveRequest = leaveRepository.findById(new ObjectId(leaveId))
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + leaveId));

        leaveRequest.setStatus(LeaveStatus.APPROVED);
        leaveRequest.setReviewedAt(Instant.now());

        return leaveMapper.toResponse(leaveRepository.save(leaveRequest));
    }

    @Override
    public LeaveResponse reject(String leaveId) {
        LeaveRequest leaveRequest = leaveRepository.findById(new ObjectId(leaveId))
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + leaveId));

        leaveRequest.setStatus(LeaveStatus.REJECTED);
        leaveRequest.setReviewedAt(Instant.now());

        return leaveMapper.toResponse(leaveRepository.save(leaveRequest));
    }

    @Override
    public List<LeaveResponse> getByEmployee(String employeeId) {
        return leaveRepository.findByEmployeeId(employeeId)
                .stream()
                .map(leaveMapper::toResponse)
                .toList();
    }

    @Override
    public List<LeaveResponse> getByStatus(LeaveStatus status) {
        return leaveRepository.findByStatus(status)
                .stream()
                .map(leaveMapper::toResponse)
                .toList();
    }
}
