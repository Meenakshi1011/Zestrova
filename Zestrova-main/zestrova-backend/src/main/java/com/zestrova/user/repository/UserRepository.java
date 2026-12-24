package com.zestrova.user.repository;

import com.zestrova.user.entity.User;
import com.zestrova.user.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);

    long countByRole(UserRole role);
}