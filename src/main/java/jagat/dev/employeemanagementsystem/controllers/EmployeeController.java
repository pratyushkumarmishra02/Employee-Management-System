package jagat.dev.employeemanagementsystem.controllers;

import jagat.dev.employeemanagementsystem.DTO.EmployeeRequest;
import jagat.dev.employeemanagementsystem.DTO.EmployeeResponse;
import jagat.dev.employeemanagementsystem.entity.Employee;
import jagat.dev.employeemanagementsystem.enums.EmploymentStatus;
import jagat.dev.employeemanagementsystem.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Tag(
        name = "Employee Management APIs",
        description = "APIs for creating, retrieving, updating, deleting, and searching employees"
)
public class EmployeeController {

    private final EmployeeService employeeService;

    @Operation(
            summary = "Create a new employee",
            description = "Creates a new employee record. The employee email must be unique."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Employee created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = EmployeeResponse.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid request payload", content = @Content),
            @ApiResponse(responseCode = "409", description = "Employee email already exists", content = @Content)
    })
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PostMapping
    public ResponseEntity<EmployeeResponse> create(
            @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(request));
    }

    @Operation(
            summary = "Get employee by ID",
            description = "Fetches a single employee using the employee document ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Employee found successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = EmployeeResponse.class)
                    )
            ),
            @ApiResponse(responseCode = "404", description = "Employee not found", content = @Content)
    })
    @PreAuthorize("hasAnyRole('ADMIN','HR') or @authz.isSelfEmployee(#id, authentication) or @authz.isManagerOfEmployee(#id, authentication)")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getById(
            @Parameter(
                    description = "Unique MongoDB String of the employee",
                    schema = @Schema(type = "string"),
                    example = "EMP001"
            )
            @PathVariable("id") String id) {
        return ResponseEntity.ok(employeeService.getById(id));
    }

    @Operation(
            summary = "Get all employees",
            description = "Retrieves a list of all employees"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Employees retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = EmployeeResponse.class))
                    )
            )
    })
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAll() {
        return ResponseEntity.ok(employeeService.getAll());
    }

    @Operation(
            summary = "Update employee by ID",
            description = "Updates an existing employee's details using the employee ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Employee updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = EmployeeResponse.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid request payload", content = @Content),
            @ApiResponse(responseCode = "404", description = "Employee not found", content = @Content),
            @ApiResponse(responseCode = "409", description = "Employee email already exists", content = @Content)
    })
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> update(
            @Parameter(
                    description = "Unique MongoDB String of the employee",
                    schema = @Schema(type = "string"),
                    example = "EMP001"
            )
            @PathVariable String id,
            @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.update(id, request));
    }

    @Operation(
            summary = "Delete employee by ID",
            description = "Deletes an employee record using the employee ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Employee deleted successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "Employee not found", content = @Content)
    })
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "Unique MongoDB Sting of the employee",
                    schema = @Schema(type = "string"),
                    example = "EMP001"
            )
            @PathVariable String id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

/*    @Operation(
            summary = "Search employees",
            description = "Search employees by department, status, or both. If no filters are provided, all employees are returned."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Employees retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = EmployeeResponse.class))
                    )
            )
    })
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> search(
            @Parameter(description = "Department name", example = "IT")
            @RequestParam(required = false) String department,

            @Parameter(description = "Employment status", example = "ACTIVE")
            @RequestParam(required = false) EmploymentStatus status) {
        return ResponseEntity.ok(employeeService.search(department, status));
    }*/
}