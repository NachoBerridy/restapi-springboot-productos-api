package com.utn.productos_api.dto;

import com.utn.productos_api.model.Categoria;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para las respuestas de productos.
 * Incluye todos los campos del producto incluyendo el ID.
 * Solo lectura, sin validaciones.
 */
@Schema(description = "Respuesta con información completa de un producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {

    @Schema(description = "Identificador único del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Laptop HP")
    private String nombre;

    @Schema(description = "Descripción detallada del producto", example = "Laptop 15 pulgadas con 8GB RAM")
    private String descripcion;

    @Schema(description = "Precio del producto", example = "850.50")
    private Double precio;

    @Schema(description = "Cantidad disponible en stock", example = "10")
    private Integer stock;

    @Schema(description = "Categoría del producto", example = "ELECTRONICA")
    private Categoria categoria;
}
