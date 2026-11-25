package kh.edu.istad.restdemo.dto.department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDepartmentRequest(
        @NotBlank(message = "Name must not be blank")
        @Size(min = 2, max = 100)
        String name
) {
}
