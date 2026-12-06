
package kh.edu.istad.restdemo.dto.media;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record MediaRequest(
        @NotBlank(message = "File name must not be blank")
        String fileName,

        @NotBlank(message = "Content type must not be blank")
        String contentType,

        @NotNull(message = "Size must not be null")
        @PositiveOrZero(message = "Size must be zero or positive")
        Long size,

        @NotBlank(message = "URL must not be blank")
        String url
) {
}
