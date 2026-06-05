package jagat.dev.employeemanagementsystem.services.serviveImpl;

import jagat.dev.employeemanagementsystem.DTO.AttendanceResponse;
import jagat.dev.employeemanagementsystem.entity.Attendance;
import jagat.dev.employeemanagementsystem.enums.AttendanceStatus;
import jagat.dev.employeemanagementsystem.exceptions.DuplicateResourceException;
import jagat.dev.employeemanagementsystem.exceptions.ResourceNotFoundException;
import jagat.dev.employeemanagementsystem.mapper.AttendanceMapper;
import jagat.dev.employeemanagementsystem.repositories.AttendanceRepository;
import jagat.dev.employeemanagementsystem.repositories.EmployeeRepository;
import jagat.dev.employeemanagementsystem.services.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceMapper attendanceMapper;

    @Override
    public AttendanceResponse checkIn(String employeeId) {
        ObjectId empId = new ObjectId(employeeId);

        if (!employeeRepository.existsById(empId)) {
            throw new ResourceNotFoundException("Employee not found with id: " + employeeId);
        }

        LocalDate today = LocalDate.now();
        attendanceRepository.findByEmployeeIdAndDate(empId, today)
                .ifPresent(a -> {
                    throw new DuplicateResourceException("Attendance already marked for employee today");
                });

        Attendance attendance = Attendance.builder()
                .employeeId(empId)
                .date(today)
                .checkIn(Instant.now())
                .status(AttendanceStatus.PRESENT)
                .build();

        return attendanceMapper.toResponse(attendanceRepository.save(attendance));
    }

    @Override
    public AttendanceResponse checkOut(String employeeId) {
        ObjectId empId = new ObjectId(employeeId);
        LocalDate today = LocalDate.now();

        Attendance attendance = attendanceRepository.findByEmployeeIdAndDate(empId, today)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found for employee today"));

        attendance.setCheckOut(Instant.now());
        return attendanceMapper.toResponse(attendanceRepository.save(attendance));
    }

    @Override
    public List<AttendanceResponse> getByEmployee(String employeeId) {
        return attendanceRepository.findByEmployeeId(new ObjectId(employeeId))
                .stream()
                .map(attendanceMapper::toResponse)
                .toList();
    }

    @Override
    public List<AttendanceResponse> getByDate(LocalDate date) {
        return attendanceRepository.findByDate(date)
                .stream()
                .map(attendanceMapper::toResponse)
                .toList();
    }
}