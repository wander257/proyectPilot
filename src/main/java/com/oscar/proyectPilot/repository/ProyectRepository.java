
package com.oscar.proyectPilot.repository;

import com.oscar.proyectPilot.entity.Proyect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectRepository extends JpaRepository<Proyect, Long> {
}