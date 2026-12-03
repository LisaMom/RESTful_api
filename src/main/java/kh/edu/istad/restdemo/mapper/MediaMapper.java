
package kh.edu.istad.restdemo.mapper;

import kh.edu.istad.restdemo.domain.Media;
import kh.edu.istad.restdemo.dto.media.MediaResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MediaMapper {

    MediaResponse toResponse(Media media);

}
