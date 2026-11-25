package kh.edu.istad.restdemo.dto.department;

import java.math.BigDecimal;
import java.util.UUID;

public record DepartmentStatisticsResponse(
        UUID departmentId,
        String departmentName,
        long totalEmployees,
        long activeEmployees,
        BigDecimal averageSalary
) {

}
