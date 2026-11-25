package kh.edu.istad.restdemo.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record TransferRequest(
        @NotNull(message = "Department ID must not be null")
        UUID departmentId
) {
}
