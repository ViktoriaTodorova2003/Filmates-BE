package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.ActorEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ActorRepository extends JpaRepository<ActorEntity, Long>
{
    boolean existsById(Long id);

    ActorEntity findByName (String name);
}
