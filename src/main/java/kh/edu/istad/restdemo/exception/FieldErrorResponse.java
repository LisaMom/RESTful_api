package kh.edu.istad.restdemo.exception;

import lombok.Builder;

@Builder
public record FieldErrorResponse(
        String message,
        String field
) {

}
