package kh.edu.istad.restdemo.dto.department;

import java.util.UUID;

public record DepartmentResponse(
        UUID id,
        String name,
        boolean isActive
) {
}
