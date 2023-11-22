package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long>
{
    boolean existsById(Long id);
    UserEntity findByUsername(String username);
}
