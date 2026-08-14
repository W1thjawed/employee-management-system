package com.champion.EmsApplication.repository;

import com.champion.EmsApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByRole(String role);
}
