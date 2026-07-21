
package com.oscar.proyectPilot.repository;

import com.oscar.proyectPilot.entity.Role;
import com.oscar.proyectPilot.enums.RoleStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);

    List<Role> findByStatus(RoleStatus status);

    boolean existsByName(String name);

}