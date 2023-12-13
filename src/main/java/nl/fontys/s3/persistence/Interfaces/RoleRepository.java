package nl.fontys.s3.persistence.Interfaces;

import nl.fontys.s3.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {

    @Modifying
    @Query("DELETE FROM RoleEntity r WHERE r.user.id = :userId")
    void deleteByUserId(@Param("userId") Long userId);
}
