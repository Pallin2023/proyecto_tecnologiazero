package com.tecnologiazero.controller;

import com.tecnologiazero.service.ReporteExcelService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/reportes")
public class ReporteExcelController {

    private final ReporteExcelService reporteExcelService;

    public ReporteExcelController(ReporteExcelService reporteExcelService) {
        this.reporteExcelService = reporteExcelService;
    }

    @GetMapping("/alumnos/excel")
    public ResponseEntity<byte[]> descargarAlumnos() throws IOException {
        byte[] archivo = reporteExcelService.exportarAlumnos();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"alumnos.xlsx\""
                )
                .header(HttpHeaders.CACHE_CONTROL, "no-store")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                ))
                .body(archivo);
    }
}