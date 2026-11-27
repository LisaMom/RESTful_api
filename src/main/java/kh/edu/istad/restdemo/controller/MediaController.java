package kh.edu.istad.restdemo.controller;

import kh.edu.istad.restdemo.dto.MediaRequest;
import kh.edu.istad.restdemo.dto.MediaResponse;
import kh.edu.istad.restdemo.service.MediaService;
import lombok.RequiredArgsConstructor;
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

    @GetMapping("/{name}")
    public MediaResponse getAll(@PathVariable String name) {

        return mediaService.getMediaByName(name);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public MediaResponse create(@RequestParam("file") MultipartFile file) {
        return mediaService.uploadMediaSingle(file);
    }
}
