package jagat.dev.employeemanagementsystem.services;

/*
import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import jagat.dev.employeemanagementsystem.exceptions.DuplicateResourceException;
import jagat.dev.employeemanagementsystem.exceptions.ResourceNotFoundException;
import jagat.dev.employeemanagementsystem.mapper.EmployeeMapper;
import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.DTO.EmployeeRequest;
import jagat.dev.employeemanagementsystem.DTO.EmployeeResponse;
import jagat.dev.employeemanagementsystem.repositories.EmployeeRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeResponse create(EmployeeRequest request) {
        if (employeeRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists");
        }

        Employee employee = EmployeeMapper.toEntity(request);
        employee.setStatus(EmploymentStatus.ACTIVE);

        Employee saved = employeeRepository.save(employee);
        System.out.println("Saved employee id = " + saved.getId());

        return EmployeeMapper.toResponse(saved);
    }

    public EmployeeResponse getById(ObjectId id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        return EmployeeMapper.toResponse(employee);
    }

    public List<EmployeeResponse> getAll() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    public EmployeeResponse update(ObjectId id, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employee.setFullName(request.getFullName());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setPhone(request.getPhone());
        employee.setSalary(request.getSalary());

        return EmployeeMapper.toResponse(employeeRepository.save(employee));
    }

    public void delete(ObjectId id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found");
        }
        employeeRepository.deleteById(id);
    }
}
*/
import jagat.dev.employeemanagementsystem.DTO.EmployeeRequest;
import jagat.dev.employeemanagementsystem.DTO.EmployeeResponse;
import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request);
    EmployeeResponse getById(String id);
    List<EmployeeResponse> getAll();
    EmployeeResponse update(String id, EmployeeRequest request);
    void delete(String id);
/*
    List<Employee> search(String departmentId, EmploymentStatus status);
*/
}