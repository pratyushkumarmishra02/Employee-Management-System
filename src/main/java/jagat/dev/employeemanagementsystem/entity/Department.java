package jagat.dev.employeemanagementsystem.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "departments")
public class Department {
    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String name;

    private String description;
}
