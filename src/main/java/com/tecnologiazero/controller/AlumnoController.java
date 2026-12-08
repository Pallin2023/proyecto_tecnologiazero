package com.tecnologiazero.controller;

import com.tecnologiazero.model.Alumno;
import com.tecnologiazero.service.AlumnoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
@CrossOrigin(origins = "*")
public class AlumnoController {
    private static final Logger logger =
            LoggerFactory.getLogger(AlumnoController.class);

    private final AlumnoService service;


    public AlumnoController(AlumnoService service) {
        this.service = service;
    }


    @GetMapping
    public List<Alumno> listar() {
        logger.info("Consultando la lista de alumnos");
        return service.listar();
    }

    @GetMapping("/{id}")
    public Alumno obtener(@PathVariable Long id) {
        logger.info("Buscando alumno con id: {}", id);

        try {
            Alumno alumno = service.obtener(id);

            if (alumno == null) {
                logger.warn("No se encontró un alumno con id: {}", id);
            }

            return alumno;

        } catch (RuntimeException e) {
            logger.error("Error al buscar el alumno con id: {}", id, e);
            throw e;
        }
    }






    @GetMapping("/buscar")
    public List<Alumno> buscar(@RequestParam String texto) {
        return service.buscar(texto);
    }

    @PostMapping
    public Alumno registrar(@RequestBody Alumno alumno) {
        return service.registrar(alumno);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable Long id, @RequestBody Alumno alumno) {
        return service.actualizar(id, alumno);
    }

    @PatchMapping("/{id}/desactivar")
    public Alumno desactivar(@PathVariable Long id) {
        return service.desactivar(id);
    }
}
