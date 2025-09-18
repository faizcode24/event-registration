package com.example.eventregistration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eventregistration.model.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
