
package kh.edu.istad.restdemo.mapper;

import kh.edu.istad.restdemo.domain.Media;
import kh.edu.istad.restdemo.dto.media.MediaRequest;
import kh.edu.istad.restdemo.dto.media.MediaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MediaMapper {

    MediaResponse toResponse(Media media);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Media fromRequest(MediaRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateMediaFromRequest(MediaRequest request, @MappingTarget Media media);

}
