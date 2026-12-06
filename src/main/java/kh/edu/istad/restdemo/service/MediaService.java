
package kh.edu.istad.restdemo.service;

import kh.edu.istad.restdemo.dto.media.MediaRequest;
import kh.edu.istad.restdemo.dto.media.MediaResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {

    MediaResponse createMedia(MediaRequest request);

    MediaResponse getMediaByName(String name);

    Page<MediaResponse> findAllMedia(Pageable pageable);

    MediaResponse getMediaById(Long id);

    MediaResponse uploadMediaSingle(MultipartFile file);

    List<MediaResponse> uploadMediaMulti(List<MultipartFile> files);

    MediaResponse updateMediaById(Long id, MediaRequest request);

    void deleteMediaById(Long id);

}
