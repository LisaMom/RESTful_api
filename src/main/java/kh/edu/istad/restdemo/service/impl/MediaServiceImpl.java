
package kh.edu.istad.restdemo.service.impl;

import kh.edu.istad.restdemo.domain.Media;
import kh.edu.istad.restdemo.dto.media.MediaRequest;
import kh.edu.istad.restdemo.dto.media.MediaResponse;
import kh.edu.istad.restdemo.mapper.MediaMapper;
import kh.edu.istad.restdemo.repository.MediaRepository;
import kh.edu.istad.restdemo.service.MediaService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final MediaRepository mediaRepository;
    private final MediaMapper mediaMapper;

    @Value("${media.server-path}")
    private String mediaLocation;

    @Value("${media.base-uri}")
    private String baseUri;

    private static final Set<String> ALLOWED_TYPES = Set.of(
            "image/jpeg",
            "image/png",
            "image/webp",
            "image/gif",
            "image/bmp"
    );

    // Create media record
    @Override
    public MediaResponse createMedia(MediaRequest request) {
        Media media = mediaMapper.fromRequest(request);
        Media savedMedia = mediaRepository.save(media);
        return mediaMapper.toResponse(savedMedia);
    }

    // Get media by filename
    @Override
    public MediaResponse getMediaByName(String name) {

        Media media = mediaRepository.findByFileName(name)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found"
                ));

        return mediaMapper.toResponse(media);
    }

    // Get all media with pagination
    @Override
    public Page<MediaResponse> findAllMedia(Pageable pageable) {

        return mediaRepository.findAll(pageable)
                .map(mediaMapper::toResponse);
    }

    // Get media by ID
    @Override
    public MediaResponse getMediaById(Long id) {

        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found with id: " + id
                ));

        return mediaMapper.toResponse(media);
    }

    // Upload single media
    @Override
    public MediaResponse uploadMediaSingle(MultipartFile file) {

        // 1. Validate file
        validateFile(file);

        try {

            // 2. Generate unique filename
            String extension = StringUtils.getFilenameExtension(
                    file.getOriginalFilename()
            );

            String newName = UUID.randomUUID() + "." + extension;

            // 3. Create upload directory
            Path uploadPath = getUploadPath();

            Files.createDirectories(uploadPath);

            // 4. Save physical file
            Path target = uploadPath.resolve(newName).normalize();

            Files.copy(
                    file.getInputStream(),
                    target,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // 5. Save metadata into database
            Media media = new Media();

            media.setFileName(newName);
            media.setContentType(file.getContentType());
            media.setSize(Files.size(target));
            media.setUrl(baseUri + newName);

            Media savedMedia = mediaRepository.save(media);

            // 6. Return response
            return mediaMapper.toResponse(savedMedia);

        } catch (IOException exception) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error uploading media file"
            );
        }
    }

    // Upload multiple media
    @Override
    public List<MediaResponse> uploadMediaMulti(
            List<MultipartFile> files
    ) {

        return files.stream()
                .map(this::uploadMediaSingle)
                .toList();
    }

    // Update media metadata
    @Override
    public MediaResponse updateMediaById(
            Long id,
            MediaRequest request
    ) {

        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found with id: " + id
                ));

        mediaMapper.updateMediaFromRequest(request, media);

        Media updatedMedia = mediaRepository.save(media);

        return mediaMapper.toResponse(updatedMedia);
    }

    // Delete media
    @Override
    public void deleteMediaById(Long id) {

        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found with id: " + id
                ));

        try {

            if (StringUtils.hasText(media.getFileName())) {
                Path uploadPath = getUploadPath();
                Path target = uploadPath
                        .resolve(media.getFileName())
                        .normalize();

                // Delete physical file if it exists inside uploadPath
                if (target.startsWith(uploadPath)) {
                    Files.deleteIfExists(target);
                }
            }

            // Delete database record
            mediaRepository.delete(media);

        } catch (IOException exception) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error deleting media file"
            );
        }
    }

    // Validate uploaded file
    private void validateFile(MultipartFile file) {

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

        String extension = StringUtils.getFilenameExtension(
                file.getOriginalFilename()
        );

        if (!StringUtils.hasText(extension)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "File extension is required"
            );
        }
    }

    // Get upload directory
    private Path getUploadPath() {

        return Path.of(mediaLocation)
                .toAbsolutePath()
                .normalize();
    }
}
