package com.tecnologiazero.service;

import com.tecnologiazero.model.Alumno;
import com.tecnologiazero.repository.AlumnoRepository;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class ReporteExcelService {

    private final AlumnoRepository alumnoRepository;

    public ReporteExcelService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public byte[] exportarAlumnos() throws IOException {
        try (Workbook libro = new XSSFWorkbook();
             ByteArrayOutputStream salida = new ByteArrayOutputStream()) {

            Sheet hoja = libro.createSheet("Alumnos");

            // Estilo para los títulos
            Font fuente = libro.createFont();
            fuente.setBold(true);

            CellStyle estilo = libro.createCellStyle();
            estilo.setFont(fuente);

            String[] titulos = {
                    "ID", "DNI", "Nombres", "Correo", "Teléfono", "Estado"
            };

            Row encabezado = hoja.createRow(0);

            for (int i = 0; i < titulos.length; i++) {
                Cell celda = encabezado.createCell(i);
                celda.setCellValue(titulos[i]);
                celda.setCellStyle(estilo);
            }

            // Agregar los alumnos de MySQL
            int numeroFila = 1;

            for (Alumno alumno : alumnoRepository.findAll()) {
                Row fila = hoja.createRow(numeroFila++);

                fila.createCell(0).setCellValue(
                        String.valueOf(alumno.getId()));
                fila.createCell(1).setCellValue(
                        StringUtils.defaultString(alumno.getDni()));
                fila.createCell(2).setCellValue(
                        StringUtils.defaultString(alumno.getNombres()));
                fila.createCell(3).setCellValue(
                        StringUtils.defaultString(alumno.getCorreo()));
                fila.createCell(4).setCellValue(
                        StringUtils.defaultString(alumno.getTelefono()));
                fila.createCell(5).setCellValue(
                        alumno.isActivo() ? "Activo" : "Inactivo");
            }

            // Ancho de las columnas
            int[] anchos = {10, 14, 35, 40, 18, 14};

            for (int i = 0; i < anchos.length; i++) {
                hoja.setColumnWidth(i, anchos[i] * 256);
            }

            hoja.createFreezePane(0, 1);

            libro.write(salida);
            return salida.toByteArray();
        }
    }
}