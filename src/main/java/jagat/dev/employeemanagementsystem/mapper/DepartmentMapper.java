package jagat.dev.employeemanagementsystem.mapper;

import jagat.dev.employeemanagementsystem.DTO.DepartmentRequest;
import jagat.dev.employeemanagementsystem.DTO.DepartmentResponse;
import jagat.dev.employeemanagementsystem.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentRequest request) {
        return Department.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
    }

    public DepartmentResponse toResponse(Department department) {
        return DepartmentResponse.builder()
                .id(department.getId() != null ? department.getId().toHexString() : null)
                .name(department.getName())
                .description(department.getDescription())
                .build();
    }
}