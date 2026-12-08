package com.tecnologiazero.service;

import com.tecnologiazero.model.Alumno;
import com.tecnologiazero.repository.AlumnoRepository;
import org.springframework.stereotype.Service;
import com.google.common.base.Preconditions;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class AlumnoService {
    private static final Logger log =
            LoggerFactory.getLogger(AlumnoService.class);

    private final AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository) {
        this.repository = repository;
    }

    public List<Alumno> listar() {
        return repository.findAll();
    }

    public Alumno obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
    }

    public Alumno registrar(Alumno alumno) {
        validar(alumno);

        if (repository.existsByDni(alumno.getDni())) {
            throw new RuntimeException("Ya existe un alumno con ese DNI");
        }

        alumno.setActivo(true);

        Alumno guardado = repository.save(alumno);

        log.info("Alumno registrado correctamente. ID: {}", guardado.getId());

        return guardado;
    }

    public Alumno actualizar(Long id, Alumno datos) {
        Alumno alumno = obtener(id);
        validar(datos);

        alumno.setNombres(datos.getNombres());
        alumno.setCorreo(datos.getCorreo());
        alumno.setTelefono(datos.getTelefono());

        return repository.save(alumno);
    }

    public Alumno desactivar(Long id) {
        Alumno alumno = obtener(id);
        alumno.setActivo(false);
        return repository.save(alumno);
    }

    public List<Alumno> buscar(String texto) {
        if (texto == null || texto.isBlank()) {
            return listar();
        }

        return repository.findByDni(texto)
                .map(List::of)
                .orElseGet(() -> repository.findByNombresContainingIgnoreCase(texto));
    }

    private void validar(Alumno alumno) {
        // Guava: comprobar que se recibieron datos
        Preconditions.checkArgument(
                alumno != null,
                "Los datos del alumno son obligatorios"
        );

        // Commons: limpiar espacios de los textos
        alumno.setDni(StringUtils.trimToEmpty(alumno.getDni()));
        alumno.setNombres(StringUtils.normalizeSpace(alumno.getNombres()));
        alumno.setCorreo(StringUtils.trimToEmpty(alumno.getCorreo()));

        // Guava: validar los campos
        Preconditions.checkArgument(
                alumno.getDni().matches("\\d{8}"),
                "El DNI debe tener 8 dígitos"
        );

        Preconditions.checkArgument(
                StringUtils.isNotBlank(alumno.getNombres()),
                "Los nombres son obligatorios"
        );

        Preconditions.checkArgument(
                alumno.getCorreo().matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$"),
                "Correo electrónico no válido"
        );
    }
}
