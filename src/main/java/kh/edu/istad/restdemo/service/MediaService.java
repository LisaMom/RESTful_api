package kh.edu.istad.restdemo.service;

import kh.edu.istad.restdemo.dto.MediaResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

public interface MediaService  {

//    List<MediaResponse> getAll();

    MediaResponse getMediaByName(String name);

    MediaResponse uploadMediaSingle(MultipartFile file);

}
