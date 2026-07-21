package com.oscar.proyectPilot.repository;

import com.oscar.proyectPilot.entity.TeamProyect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamProyectRepository extends JpaRepository<TeamProyect, Long> {
}