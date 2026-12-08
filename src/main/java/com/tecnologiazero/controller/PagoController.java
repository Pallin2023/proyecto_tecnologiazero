package com.tecnologiazero.controller;

import com.tecnologiazero.dto.PagoRequest;
import com.tecnologiazero.model.Pago;
import com.tecnologiazero.service.PagoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins = "*")
public class PagoController {

    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pago> listar() {
        return service.listar();
    }

    @PostMapping
    public Pago registrar(@RequestBody PagoRequest request) {
        return service.registrar(request.getMatriculaId(), request.getMonto());
    }
}
