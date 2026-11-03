package kh.edu.istad.restdemo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EmployeeResponse(
        Integer id,
        String name,
        String email,
        BigDecimal salary,
        LocalDateTime hireDate,
        Boolean isActive
) {
}
