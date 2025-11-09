package com.utn.productos_api.dto;

import com.utn.productos_api.model.Categoria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para las respuestas de productos.
 * Incluye todos los campos del producto incluyendo el ID.
 * Solo lectura, sin validaciones.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private Categoria categoria;
}
