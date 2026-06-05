package jagat.dev.employeemanagementsystem.entity;

import jagat.dev.employeemanagementsystem.enums.RoleName;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "roles")
public class Role {
    @Id
    private ObjectId id;
    private RoleName name;
}