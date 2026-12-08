package com.tecnologiazero.repository;

import com.tecnologiazero.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    Optional<Alumno> findByDni(String dni);
    List<Alumno> findByNombresContainingIgnoreCase(String nombres);
    boolean existsByDni(String dni);
}
