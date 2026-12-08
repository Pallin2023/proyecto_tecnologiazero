package com.tecnologiazero.service;

import com.tecnologiazero.model.Alumno;
import com.tecnologiazero.model.Curso;
import com.tecnologiazero.model.Matricula;
import com.tecnologiazero.repository.AlumnoRepository;
import com.tecnologiazero.repository.CursoRepository;
import com.tecnologiazero.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlumnoRepository alumnoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(
            MatriculaRepository matriculaRepository,
            AlumnoRepository alumnoRepository,
            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alumnoRepository = alumnoRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<Matricula> listar() {
        return matriculaRepository.findAll();
    }

    public Matricula registrar(Long alumnoId, Long cursoId) {
        Alumno alumno = alumnoRepository.findById(alumnoId)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        if (!alumno.isActivo()) {
            throw new RuntimeException("El alumno está desactivado");
        }

        if (!curso.isActivo()) {
            throw new RuntimeException("El curso no está disponible");
        }

        if (matriculaRepository.existsByAlumnoIdAndCursoIdAndEstado(alumnoId, cursoId, "ACTIVA")) {
            throw new RuntimeException("El alumno ya está matriculado en este curso");
        }

        long matriculados = matriculaRepository.countByCursoIdAndEstado(cursoId, "ACTIVA");

        if (matriculados >= curso.getCupos()) {
            throw new RuntimeException("No hay cupos disponibles para este curso");
        }

        Matricula matricula = new Matricula();
        matricula.setAlumno(alumno);
        matricula.setCurso(curso);
        matricula.setCostoPactado(curso.getCosto());
        matricula.setFecha(LocalDateTime.now());
        matricula.setEstado("ACTIVA");

        return matriculaRepository.save(matricula);
    }

    public List<Matricula> historialAlumno(Long alumnoId) {
        return matriculaRepository.findByAlumnoId(alumnoId);
    }
}
