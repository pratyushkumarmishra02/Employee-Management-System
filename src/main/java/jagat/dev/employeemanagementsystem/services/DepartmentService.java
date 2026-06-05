package jagat.dev.employeemanagementsystem.services;

import jagat.dev.employeemanagementsystem.DTO.DepartmentRequest;
import jagat.dev.employeemanagementsystem.DTO.DepartmentResponse;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

public interface DepartmentService {
    DepartmentResponse create(DepartmentRequest request);
    DepartmentResponse getById(String id);
    List<DepartmentResponse> getAll();
    DepartmentResponse update(String id, DepartmentRequest request);
    void delete(String id);
}