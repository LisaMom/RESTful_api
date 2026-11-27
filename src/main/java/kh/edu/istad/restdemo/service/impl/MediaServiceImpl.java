package kh.edu.istad.restdemo.service.impl;

import kh.edu.istad.restdemo.dto.MediaResponse;
import kh.edu.istad.restdemo.service.MediaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.UUID;

@Service
public class MediaServiceImpl implements MediaService {

    @Value("${media.server-path}") // Ensure this matches your application.properties/yml key
    private String mediaLocation;

    @Value("${media.base-uri}")    // e.g., http://localhost:8080/media/
    private String baseUri;

    private static final Set<String> ALLOWED_TYPES = Set.of("image/jpeg", "image/png", "image/webp", "image/gif", "image/bmp");


//    @Override
//    public List<MediaResponse> getAll() {
//        try {
//            Path uploadPath = Path.of(mediaLocation)
//                    .toAbsolutePath()
//                    .normalize();
//
//            if (!Files.exists(uploadPath)) {
//                return List.of();
//            }
//
//            try (Stream<Path> paths = Files.list(uploadPath)) {
//                return paths
//                        .filter(Files::isRegularFile)
//                        .map(path -> getMediaByName(path.getFileName().toString()))
//                        .toList();
//            }
//        } catch (IOException ex) {
//            throw new ResponseStatusException(
//                    HttpStatus.INTERNAL_SERVER_ERROR,
//                    "Failed to list media files"
//            );
//        }
//    }

    @Override
    public MediaResponse getMediaByName(String name) {
        try {
            Path uploadPath = Path.of(mediaLocation)
                    .toAbsolutePath()
                    .normalize();

            Path target = uploadPath.resolve(name).normalize();

            // Check if the file actually exists
            if (!Files.exists(target) || !Files.isRegularFile(target)) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media file not found"
                );
            }

            String fileName = target.getFileName().toString();
            String contentType = Files.probeContentType(target);
            Long size = Files.size(target);

            return MediaResponse.builder()
                    .fileName(fileName)
                    .contentType(contentType)
                    .size(size)
                    .url(baseUri + fileName)
                    .build();

        } catch (IOException ex) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error reading media file"
            );
        }
    }

    @Override
    public MediaResponse uploadMediaSingle(MultipartFile file) {
        // 1. Validate empty file & content type
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "File must not be empty"
            );
        }

        if (!ALLOWED_TYPES.contains(file.getContentType())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid media type"
            );
        }

        try {
            // 2. Extract extension
            String extension = StringUtils.getFilenameExtension(
                    file.getOriginalFilename()
            );

            // 3. Generate new unique name
            String newName = UUID.randomUUID() + "." + extension;

            // 4. Prepare upload directory & copy file
            Path uploadPath = Path.of(mediaLocation)
                    .toAbsolutePath()
                    .normalize();

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path target = uploadPath.resolve(newName);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            // 5. Return response
            return MediaResponse.builder()
                    .fileName(newName)
                    .size(Files.size(target))
                    .contentType(file.getContentType())
                    .url(baseUri + newName)
                    .build();

        } catch (IOException exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error uploading media file"
            );
        }
    }

}

