package jagat.dev.employeemanagementsystem.repositories;

import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import jagat.dev.employeemanagementsystem.entity.Employee;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface EmployeeRepository extends MongoRepository<Employee, ObjectId> {
    Optional<Employee> findByUserId(String id);
    Optional<Employee> findByEmployeeId(String employeeId);
    Optional<Employee> findByEmail(String email);
    boolean existsByEmployeeId(String employeeId);
    long deleteByEmployeeId(String employeeId);
    List<Employee> findByDepartmentIgnoreCase(String department);
    List<Employee> findByStatus(EmploymentStatus status);
    List<Employee> findByFullNameContainingIgnoreCase(String keyword);
    List<Employee> findByDepartment(String department);
    List<Employee> findByDepartmentAndStatus(String department, EmploymentStatus status);
}