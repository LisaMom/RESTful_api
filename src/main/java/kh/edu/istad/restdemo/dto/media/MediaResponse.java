
package kh.edu.istad.restdemo.dto.media;

import java.time.LocalDateTime;
import java.util.UUID;

public record MediaResponse(
        UUID id,
        String fileName,
        String contentType,
        Long size,
        String url,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
