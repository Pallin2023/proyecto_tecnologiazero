package com.tecnologiazero.service;

import com.tecnologiazero.model.Matricula;
import com.tecnologiazero.model.Pago;
import com.tecnologiazero.repository.MatriculaRepository;
import com.tecnologiazero.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final MatriculaRepository matriculaRepository;

    public PagoService(PagoRepository pagoRepository, MatriculaRepository matriculaRepository) {
        this.pagoRepository = pagoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    public List<Pago> listar() {
        return pagoRepository.findAll();
    }

    public Pago registrar(Long matriculaId, BigDecimal monto) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El monto debe ser mayor que cero");
        }

        Matricula matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));

        BigDecimal pagado = pagoRepository.findByMatriculaId(matriculaId).stream()
                .map(Pago::getMonto).reduce(BigDecimal.ZERO, BigDecimal::add);
        if (matricula.getCostoPactado() == null) {
            throw new RuntimeException(
                    "Esta matrícula antigua necesita tener registrado su costo pactado"
            );
        }

        BigDecimal saldo = matricula.getCostoPactado().subtract(pagado);
        if (monto.compareTo(saldo) > 0) {
            throw new RuntimeException("El pago supera el saldo pendiente de S/ " + saldo);
        }

        Pago pago = new Pago();
        pago.setMatricula(matricula);
        pago.setMonto(monto);
        pago.setFecha(LocalDateTime.now());
        pago.setEstado("PAGADO");

        return pagoRepository.save(pago);
    }
}
