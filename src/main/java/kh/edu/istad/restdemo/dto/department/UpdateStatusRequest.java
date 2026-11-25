package kh.edu.istad.restdemo.dto.department;

import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull(message = "Status is required")
        Boolean status
) {

}