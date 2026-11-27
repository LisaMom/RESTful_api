package kh.edu.istad.restdemo.dto;

public record MediaRequest(
        String fileName,

        String contentType,

        long size,

        String url
) {
}
