
package kh.edu.istad.restdemo.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreateEmployeeRequest(

        @NotBlank(message = "Name must not be blank")
        @Size(min = 2, max = 100)
        String name,

        @Nullable
        String profileUrl,

        @NotBlank(message = "Email must not be blank")
        @Email(message = "Invalid email format")
        String email,

        @NotNull(message = "Salary must not be null")
        @Positive(message = "Salary must be greater than 0")
        BigDecimal salary,

        @NotNull(message = "Hire date must not be null")
        @PastOrPresent(message = "Hire date must be in the past or present")
        LocalDate hireDate,

        UUID departmentId
) {
}
