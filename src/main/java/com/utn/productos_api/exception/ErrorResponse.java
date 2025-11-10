package com.utn.productos_api.exception;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase para estructurar las respuestas de error de la API.
 * Proporciona información detallada sobre los errores ocurridos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    /**
     * Marca de tiempo cuando ocurrió el error.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    /**
     * Código de estado HTTP del error.
     */
    private Integer status;

    /**
     * Nombre del error HTTP (ej: "Not Found", "Bad Request").
     */
    private String error;

    /**
     * Mensaje principal del error.
     */
    private String mensaje;

    /**
     * Ruta de la petición que generó el error.
     */
    private String path;

    /**
     * Lista de detalles adicionales del error (usado principalmente para errores de validación).
     */
    private List<String> detalles;

    /**
     * Constructor simplificado sin detalles adicionales.
     */
    public ErrorResponse(LocalDateTime timestamp, Integer status, String error, String mensaje, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
        this.path = path;
    }
}
