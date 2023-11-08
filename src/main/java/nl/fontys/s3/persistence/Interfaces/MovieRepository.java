package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<MovieEntity, Long>
{
    boolean existsById(Long id);
}
