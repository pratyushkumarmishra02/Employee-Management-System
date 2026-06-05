package jagat.dev.employeemanagementsystem.repositories;

import jagat.dev.employeemanagementsystem.entity.LeaveRequest;
import jagat.dev.employeemanagementsystem.enums.LeaveStatus;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface LeaveRepository extends MongoRepository<LeaveRequest, ObjectId> {
    List<LeaveRequest> findByEmployeeId(String employeeId);
    List<LeaveRequest> findByStatus(LeaveStatus status);
}