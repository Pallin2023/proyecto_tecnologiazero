package com.tecnologiazero.controller;

import com.tecnologiazero.dto.MatriculaRequest;
import com.tecnologiazero.model.Matricula;
import com.tecnologiazero.service.MatriculaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(origins = "*")
public class MatriculaController {

    private final MatriculaService service;

    public MatriculaController(MatriculaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Matricula> listar() {
        return service.listar();
    }

    @PostMapping
    public Matricula registrar(@RequestBody MatriculaRequest request) {
        return service.registrar(request.getAlumnoId(), request.getCursoId());
    }

    @GetMapping("/alumno/{alumnoId}")
    public List<Matricula> historial(@PathVariable Long alumnoId) {
        return service.historialAlumno(alumnoId);
    }
}
