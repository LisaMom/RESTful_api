
package kh.edu.istad.restdemo.dto.media;

public record MediaRequest(
        String fileName,
        String contentType,
        Long size,
        String url
) {
}
