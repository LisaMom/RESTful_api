
package kh.edu.istad.restdemo.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restdemo.dto.media.MediaRequest;
import kh.edu.istad.restdemo.dto.media.MediaResponse;
import kh.edu.istad.restdemo.service.MediaService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medias")
public class MediaController {

    private final MediaService mediaService;

    // CREATE MEDIA RECORD (JSON)
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public MediaResponse createMedia(
            @Valid @RequestBody MediaRequest request
    ) {
        return mediaService.createMedia(request);
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<MediaResponse> getAll(
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        return mediaService.findAllMedia(pageable);
    }

    // GET BY NAME
    @GetMapping("/name/{name}")
    public MediaResponse getMediaByName(
            @PathVariable String name
    ) {
        return mediaService.getMediaByName(name);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public MediaResponse getMediaById(
            @PathVariable Long id
    ) {
        return mediaService.getMediaById(id);
    }

    // UPLOAD SINGLE FILE
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public MediaResponse create(
            @RequestParam("file") MultipartFile file
    ) {
        return mediaService.uploadMediaSingle(file);
    }

    // UPLOAD MULTIPLE FILES
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(
            value = "/multiple",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public List<MediaResponse> createMultiple(
            @RequestParam("files") List<MultipartFile> files
    ) {
        return mediaService.uploadMediaMulti(files);
    }

    // UPDATE
    @PutMapping("/{id}")
    public MediaResponse updateMedia(
            @PathVariable Long id,
            @Valid @RequestBody MediaRequest request
    ) {
        return mediaService.updateMediaById(id, request);
    }

    // DELETE
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteMedia(
            @PathVariable Long id
    ) {
        mediaService.deleteMediaById(id);
    }
}
