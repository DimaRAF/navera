package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsersRepo extends JpaRepository<Users, UUID> {
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    Optional<Users> findOneByUsername(String username);

    @Query("""
            SELECT COUNT(u) > 0 From Users u 
            WHERE u.username = :username AND  u.userId = :userId
            """)
    public boolean isOwner(@Param("username") String username, @Param("userId") UUID userId);

    Optional<Users> findByAccountCreationToken(String token);
}
