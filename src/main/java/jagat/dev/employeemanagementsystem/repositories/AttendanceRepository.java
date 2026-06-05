package jagat.dev.employeemanagementsystem.repositories;

import jagat.dev.employeemanagementsystem.entity.Attendance;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends MongoRepository<Attendance, ObjectId> {
    Optional<Attendance> findByEmployeeIdAndDate(ObjectId employeeId, LocalDate date);
    List<Attendance> findByEmployeeId(ObjectId employeeId);
    List<Attendance> findByDate(LocalDate date);
}