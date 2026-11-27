package kh.edu.istad.restdemo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        String name,
        String profileUrl,
        String email,
        BigDecimal salary,
        LocalDate hireDate,
        Boolean isActive,
        DepartmentInfo department
) {
    public record DepartmentInfo(UUID id, String name) {}
}
