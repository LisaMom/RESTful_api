package kh.edu.istad.restdemo.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
public record MediaResponse(
        String fileName,

        String contentType,

        long size,

        String url
) {
}
