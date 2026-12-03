
package kh.edu.istad.restdemo.repository;

import kh.edu.istad.restdemo.domain.Media;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MediaRepository extends JpaRepository<Media, UUID> {

    Optional<Media> findByFileName(String fileName);

}
