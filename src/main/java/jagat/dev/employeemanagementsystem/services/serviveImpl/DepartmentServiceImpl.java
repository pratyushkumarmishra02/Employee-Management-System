package jagat.dev.employeemanagementsystem.services.serviveImpl;

import jagat.dev.employeemanagementsystem.DTO.DepartmentRequest;
import jagat.dev.employeemanagementsystem.DTO.DepartmentResponse;
import jagat.dev.employeemanagementsystem.entity.Department;
import jagat.dev.employeemanagementsystem.exceptions.DuplicateResourceException;
import jagat.dev.employeemanagementsystem.exceptions.ResourceNotFoundException;
import jagat.dev.employeemanagementsystem.mapper.DepartmentMapper;
import jagat.dev.employeemanagementsystem.repositories.DepartmentRepository;
import jagat.dev.employeemanagementsystem.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
  public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponse create(DepartmentRequest request) {
        if (departmentRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Department already exists with name: " + request.getName());
        }

        Department department = departmentMapper.toEntity(request);
        return departmentMapper.toResponse(departmentRepository.save(department));
    }

    @Override
    public DepartmentResponse getById(String id) {
        Department department = departmentRepository.findById(new ObjectId(id))
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return departmentMapper.toResponse(department);
    }

    @Override
    public List<DepartmentResponse> getAll() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponse)
                .toList();
    }

    @Override
    public DepartmentResponse update(String id, DepartmentRequest request) {
        Department department = departmentRepository.findById(new ObjectId(id))
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));

        department.setName(request.getName());
        department.setDescription(request.getDescription());

        return departmentMapper.toResponse(departmentRepository.save(department));
    }

    @Override
    public void delete(String id) {
        Department department = departmentRepository.findById(new ObjectId(id))
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        departmentRepository.delete(department);
    }
}