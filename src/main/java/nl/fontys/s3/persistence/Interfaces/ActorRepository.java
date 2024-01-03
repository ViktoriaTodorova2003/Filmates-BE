package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.ActorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface ActorRepository extends JpaRepository<ActorEntity, Long>
{
    boolean existsById(Long id);

    ActorEntity findByName (String name);

    @Query("SELECT a.id FROM ActorEntity a " +
            "JOIN MovieEntity m ON a.id IN (SELECT actor.id FROM m.actors actor) " +
            "GROUP BY a.id " +
            "ORDER BY COUNT(DISTINCT m.id) DESC " +
            "LIMIT 1")
    List<Long> findMostPopularActorsIds();

    /*@Query(value = "SELECT actor_id, COUNT(movie_id) as movie_count " +
            "FROM movie_actor " +
            "GROUP BY actor_id " +
            "HAVING movie_count = ( " +
            "    SELECT MAX(movie_count) " +
            "    FROM ( " +
            "        SELECT actor_id, COUNT(movie_id) as movie_count " +
            "        FROM your_movie_actor_table " +
            "        GROUP BY actor_id " +
            "    ) AS counts " +
            ")", nativeQuery = true)
    List<ActorEntity> findActorsWithMostMovies();*/
}
