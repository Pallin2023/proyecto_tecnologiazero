package com.tecnologiazero.repository;

import com.tecnologiazero.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    boolean existsByAlumnoIdAndCursoIdAndEstado(Long alumnoId, Long cursoId, String estado);
    List<Matricula> findByAlumnoId(Long alumnoId);
    long countByCursoIdAndEstado(Long cursoId, String estado);
}
