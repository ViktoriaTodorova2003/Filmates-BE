package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<MovieEntity, Long>
{
    boolean existsById(Long id);
    List<MovieEntity> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT DISTINCT m.id FROM MovieEntity m " +
            "JOIN m.actors a " +
            "WHERE a.id IN :actorIds")
    List<Long> findPopularMoviesIds(@Param("actorIds") List<Long> actorIds);

}
