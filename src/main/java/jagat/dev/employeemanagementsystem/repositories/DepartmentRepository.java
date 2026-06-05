package jagat.dev.employeemanagementsystem.repositories;

import jagat.dev.employeemanagementsystem.entity.Department;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DepartmentRepository extends MongoRepository<Department, ObjectId> {
    Optional<Department> findByName(String name);
    boolean existsByName(String name);
}
