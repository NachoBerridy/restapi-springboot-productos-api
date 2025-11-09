package com.utn.productos_api.dto;

import com.utn.productos_api.model.Categoria;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para crear y actualizar productos.
 * Contiene todas las validaciones necesarias para los campos de entrada.
 */
@Schema(description = "DTO para crear o actualizar un producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {

    @Schema(
        description = "Nombre del producto",
        example = "Laptop HP",
        requiredMode = Schema.RequiredMode.REQUIRED,
        minLength = 3,
        maxLength = 100
    )
    @NotNull(message = "El nombre no puede ser nulo")
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @Schema(
        description = "Descripción detallada del producto",
        example = "Laptop 15 pulgadas con 8GB RAM",
        maxLength = 500
    )
    @Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
    private String descripcion;

    @Schema(
        description = "Precio del producto en unidades monetarias",
        example = "850.50",
        requiredMode = Schema.RequiredMode.REQUIRED,
        minimum = "0.01"
    )
    @NotNull(message = "El precio no puede ser nulo")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor o igual a 0.01")
    private Double precio;

    @Schema(
        description = "Cantidad disponible en stock",
        example = "10",
        requiredMode = Schema.RequiredMode.REQUIRED,
        minimum = "0"
    )
    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock debe ser mayor o igual a 0")
    private Integer stock;

    @Schema(
        description = "Categoría a la que pertenece el producto",
        example = "ELECTRONICA",
        requiredMode = Schema.RequiredMode.REQUIRED,
        allowableValues = {"ELECTRONICA", "ROPA", "ALIMENTOS", "HOGAR", "DEPORTES"}
    )
    @NotNull(message = "La categoría no puede ser nula")
    private Categoria categoria;
}
