package com.tecnologiazero.repository;

import com.tecnologiazero.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByMatriculaId(Long matriculaId);
}
