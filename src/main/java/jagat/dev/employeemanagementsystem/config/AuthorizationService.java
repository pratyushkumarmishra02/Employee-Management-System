package jagat.dev.employeemanagementsystem.config;

import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.entity.LeaveRequest;
import jagat.dev.employeemanagementsystem.repositories.EmployeeRepository;
import jagat.dev.employeemanagementsystem.repositories.LeaveRepository;
import jagat.dev.employeemanagementsystem.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("authz")
@RequiredArgsConstructor
public class AuthorizationService {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveRepository leaveRepository;

    public boolean isSelfEmployee(String employeeId, Authentication authentication) {
        String username = authentication.getName();

        String userId = userRepository.findByUsername(username)
                .orElseThrow()
                .getId()
                .toHexString();

        Employee employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow();

        return userId.equals(employee.getUserId());
    }

    public boolean isManagerOfEmployee(String employeeId, Authentication authentication) {
        String username = authentication.getName();

        String managerUserId = userRepository.findByUsername(username)
                .orElseThrow()
                .getId()
                .toHexString();

        Employee managerEmployee = employeeRepository.findByUserId(managerUserId)
                .orElseThrow();

        Employee targetEmployee = employeeRepository.findById(new ObjectId(employeeId))
                .orElseThrow();

        return managerEmployee.getId().toHexString().equals(targetEmployee.getManagerId());
    }

    public boolean canAccessLeave(String leaveId, Authentication authentication) {
        String username = authentication.getName();

        String userId = userRepository.findByUsername(username).orElseThrow().getId().toHexString();

        Employee loggedInEmployee = employeeRepository.findByEmployeeId(userId)
                .orElseThrow();

        LeaveRequest leave = leaveRepository.findById(new ObjectId(leaveId))
                .orElseThrow();

        if (leave.getEmployeeId().equals(loggedInEmployee.getEmployeeId())) {
            return true;
        }

        Employee leaveOwner = employeeRepository.findByEmployeeId(leave.getEmployeeId()).orElseThrow();
        return loggedInEmployee.getId().toHexString().equals(leaveOwner.getManagerId());
    }
}
