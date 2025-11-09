package com.utn.productos_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para actualizar el stock de un producto.
 * Contiene únicamente el campo de stock con sus validaciones.
 */
@Schema(description = "DTO para actualizar solo el stock de un producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActualizarStockDTO {

    @Schema(
        description = "Nuevo valor del stock",
        example = "50",
        requiredMode = Schema.RequiredMode.REQUIRED,
        minimum = "0"
    )
    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock debe ser mayor o igual a 0")
    private Integer stock;
}
