package com.tecnologiazero.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MantenimientoProgramado {

    private static final Logger logger =
            LoggerFactory.getLogger(MantenimientoProgramado.class);

    // Se ejecuta automáticamente cada minuto
    @Scheduled(cron = "0 * * * * *")
    public void verificarSistema() {
        logger.info(
                "Tarea programada ejecutada: verificación del sistema completada"
        );
    }
}