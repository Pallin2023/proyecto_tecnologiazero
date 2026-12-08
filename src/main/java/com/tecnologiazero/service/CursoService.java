package com.tecnologiazero.service;

import com.tecnologiazero.model.Curso;
import com.tecnologiazero.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public List<Curso> listar() {
        return repository.findAll();
    }

    public Curso obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    public Curso registrar(Curso curso) {
        validar(curso);
        curso.setActivo(true);
        return repository.save(curso);
    }

    public Curso actualizar(Long id, Curso datos) {
        Curso curso = obtener(id);
        validar(datos);

        curso.setNombre(datos.getNombre());
        curso.setHorario(datos.getHorario());
        curso.setCosto(datos.getCosto());
        curso.setCupos(datos.getCupos());
        curso.setActivo(datos.isActivo());

        return repository.save(curso);
    }

    private void validar(Curso curso) {
        if (curso.getNombre() == null || curso.getNombre().isBlank()) {
            throw new RuntimeException("El nombre del curso es obligatorio");
        }

        if (curso.getCosto() == null || curso.getCosto().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("El costo no puede ser negativo");
        }

        if (curso.getCupos() == null || curso.getCupos() <= 0) {
            throw new RuntimeException("El curso debe tener al menos un cupo");
        }
    }
}
