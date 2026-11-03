package kh.edu.istad.restdemo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record UpdateEmployeeRequest(

        @NotBlank(message = "Name must not be blank")
        @Size(min = 2, max = 100,
                message = "Name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Email must not be blank")
        @Email(message = "Invalid email format")
        String email,

        @NotNull(message = "Salary must not be null")
        @Positive(message = "Salary must be greater than 0")
        BigDecimal salary,

        @NotNull(message = "Hire date must not be null")
        LocalDateTime hireDate,

        @NotNull(message = "Active status must not be null")
        Boolean isActive

) {
}