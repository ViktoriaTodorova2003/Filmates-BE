package nl.fontys.s3.persistence.Interfaces;


import nl.fontys.s3.persistence.entity.HashtagEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HashtagRepository extends JpaRepository<HashtagEntity, Long>
{
    boolean existsById(Long id);
}
