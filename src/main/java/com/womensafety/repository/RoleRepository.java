package com.womensafety.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.womensafety.entity.Role;
import com.womensafety.entity.ERole;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(ERole name);
}
