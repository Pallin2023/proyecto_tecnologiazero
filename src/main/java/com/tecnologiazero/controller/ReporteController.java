package com.tecnologiazero.controller;

import com.tecnologiazero.repository.AlumnoRepository;
import com.tecnologiazero.repository.CursoRepository;
import com.tecnologiazero.repository.MatriculaRepository;
import com.tecnologiazero.repository.PagoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "*")
public class ReporteController {

    private final AlumnoRepository alumnoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;
    private final PagoRepository pagoRepository;

    public ReporteController(
            AlumnoRepository alumnoRepository,
            CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository,
            PagoRepository pagoRepository) {
        this.alumnoRepository = alumnoRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
        this.pagoRepository = pagoRepository;
    }

    @GetMapping("/resumen")
    public Map<String, Long> resumen() {
        return Map.of(
                "alumnos", alumnoRepository.count(),
                "cursos", cursoRepository.count(),
                "matriculas", matriculaRepository.count(),
                "pagos", pagoRepository.count()
        );
    }
}
