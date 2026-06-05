package jagat.dev.employeemanagementsystem.mapper;

import jagat.dev.employeemanagementsystem.DTO.LeaveRequestDto;
import jagat.dev.employeemanagementsystem.DTO.LeaveResponse;
import jagat.dev.employeemanagementsystem.entity.LeaveRequest;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

@Component
public class LeaveMapper {

    public LeaveRequest toEntity(LeaveRequestDto request) {
        return LeaveRequest.builder()
                .employeeId(new ObjectId(request.getEmployeeId()))
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .build();
    }

    public LeaveResponse toResponse(LeaveRequest leaveRequest) {
        return LeaveResponse.builder()
                .id(leaveRequest.getId() != null ? leaveRequest.getId().toHexString() : null)
                .employeeId(leaveRequest.getEmployeeId() != null ? leaveRequest.getEmployeeId().toHexString() : null)
                .startDate(leaveRequest.getStartDate())
                .endDate(leaveRequest.getEndDate())
                .reason(leaveRequest.getReason())
                .status(leaveRequest.getStatus())
                .appliedAt(leaveRequest.getAppliedAt())
                .reviewedAt(leaveRequest.getReviewedAt())
                .build();
    }
}