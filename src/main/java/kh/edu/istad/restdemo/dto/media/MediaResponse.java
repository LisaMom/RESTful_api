
package kh.edu.istad.restdemo.dto.media;

import java.time.LocalDateTime;

public record MediaResponse(
        Long id,
        String fileName,
        String contentType,
        Long size,
        String url,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
