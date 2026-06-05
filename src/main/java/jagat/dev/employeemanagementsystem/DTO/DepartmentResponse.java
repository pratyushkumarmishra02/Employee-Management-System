package jagat.dev.employeemanagementsystem.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(name = "DepartmentResponse", description = "Department details returned by the API")
public class DepartmentResponse {

    private String id;
    private String name;
    private String description;
}
