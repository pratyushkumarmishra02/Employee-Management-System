package jagat.dev.employeemanagementsystem.repositories;

import jagat.dev.employeemanagementsystem.entity.Role;
import jagat.dev.employeemanagementsystem.enums.RoleName;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RoleRepository extends MongoRepository<Role, ObjectId> {
    Optional<Role> findByName(RoleName name);
}