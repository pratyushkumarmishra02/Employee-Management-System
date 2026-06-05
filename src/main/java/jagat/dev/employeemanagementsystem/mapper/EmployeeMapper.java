package jagat.dev.employeemanagementsystem.mapper;

import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.DTO.EmployeeRequest;
import jagat.dev.employeemanagementsystem.DTO.EmployeeResponse;
import lombok.Data;

@Data
public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequest request) {
        Employee employee = new Employee();
        employee.setFullName(request.getFullName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setPhone(request.getPhone());
        return employee;
    }

    public static EmployeeResponse toResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.setId(String.valueOf(employee.getId()));
        response.setFullName(employee.getFullName());
        response.setEmail(employee.getEmail());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());
        response.setStatus(employee.getStatus());
        response.setPhone(employee.getPhone());
        response.setEmployeeId(employee.getEmployeeId());
        return response;
    }
}