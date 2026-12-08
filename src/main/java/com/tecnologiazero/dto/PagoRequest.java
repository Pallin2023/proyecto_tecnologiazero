package com.tecnologiazero.dto;

import java.math.BigDecimal;

public class PagoRequest {
    private Long matriculaId;
    private BigDecimal monto;

    public Long getMatriculaId() { return matriculaId; }
    public void setMatriculaId(Long matriculaId) { this.matriculaId = matriculaId; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
}
