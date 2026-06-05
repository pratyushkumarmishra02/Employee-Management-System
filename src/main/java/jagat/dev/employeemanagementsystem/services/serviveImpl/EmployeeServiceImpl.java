package jagat.dev.employeemanagementsystem.services.serviveImpl;

import jagat.dev.employeemanagementsystem.DTO.EmployeeRequest;
import jagat.dev.employeemanagementsystem.DTO.EmployeeResponse;
import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.entity.User;
import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import jagat.dev.employeemanagementsystem.exceptions.DuplicateResourceException;
import jagat.dev.employeemanagementsystem.exceptions.ResourceNotFoundException;
import jagat.dev.employeemanagementsystem.mapper.EmployeeMapper;
import jagat.dev.employeemanagementsystem.repositories.EmployeeRepository;
import jagat.dev.employeemanagementsystem.services.EmployeeService;
import jagat.dev.employeemanagementsystem.services.SequenceGeneratorService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private static final String EMPLOYEE_SEQUENCE = "employee_sequence";
    private final EmployeeRepository employeeRepository;
    private final SequenceGeneratorService sequenceGeneratorService;

    public EmployeeResponse create(EmployeeRequest request) {
        if (employeeRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists");
        }

        Employee employee = EmployeeMapper.toEntity(request);
        long seq = sequenceGeneratorService.generateSequence(EMPLOYEE_SEQUENCE);
        employee.setEmployeeId(String.format("EMP%03d", seq));

        User user = new User();
        employee.setUserId(String.valueOf(user.getId()));

        if (employee.getStatus() == null) {
            employee.setStatus(EmploymentStatus.ACTIVE);
        }

        Employee saved = employeeRepository.save(employee);
        return EmployeeMapper.toResponse(saved);
    }

    public EmployeeResponse getById(String id) {
        Employee employee = employeeRepository.findByEmployeeId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        return EmployeeMapper.toResponse(employee);
    }

    public List<EmployeeResponse> getAll() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    public EmployeeResponse update(String id, EmployeeRequest request) {
        Employee employee = employeeRepository.findByEmployeeId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (!employee.getEmail().equals(request.getEmail())
                && employeeRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists");
        }
        employee.setManagerId(request.getManagerId());
        employee.setFullName(request.getFullName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setDateOfJoining(request.getDateOfJoining());
        employee.setStatus(request.getStatus());

        Employee updated = employeeRepository.save(employee);
        return EmployeeMapper.toResponse(updated);
    }

    public void delete(String employeeId) {
        Employee employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employeeRepository.delete(employee);
    }

/*
    public List<EmployeeResponse> search(String department, EmploymentStatus status) {
        List<Employee> employees;

        if (department != null && !department.isBlank() && status != null) {
            employees = employeeRepository.findByDepartmentAndStatus(department, status);
        } else if (department != null && !department.isBlank()) {
            employees = employeeRepository.findByDepartment(department);
        } else if (status != null) {
            employees = employeeRepository.findByStatus(status);
        } else {
            employees = employeeRepository.findAll();
        }

        return employees.stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }
*/
}
