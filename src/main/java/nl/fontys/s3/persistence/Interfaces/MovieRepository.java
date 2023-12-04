package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<MovieEntity, Long>
{
    boolean existsById(Long id);
    List<MovieEntity> findByTitleContainingIgnoreCase(String title);
}
