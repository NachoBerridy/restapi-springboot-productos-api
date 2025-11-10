package com.utn.productos_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utn.productos_api.dto.ActualizarStockDTO;
import com.utn.productos_api.dto.ProductoDTO;
import com.utn.productos_api.dto.ProductoResponseDTO;
import com.utn.productos_api.exception.ProductoNotFoundException;
import com.utn.productos_api.model.Categoria;
import com.utn.productos_api.model.Producto;
import com.utn.productos_api.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de productos.
 * Expone endpoints para operaciones CRUD y consultas.
 */
@Tag(name = "Productos", description = "API para la gestión de productos")
@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    /**
     * GET /api/productos
     * Lista todos los productos del sistema.
     * 
     * @return Lista de todos los productos como ProductoResponseDTO
     */
    @Operation(
        summary = "Listar todos los productos",
        description = "Obtiene una lista completa de todos los productos disponibles en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de productos obtenida exitosamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class))
        )
    })
    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> listarTodos() {
        List<Producto> productos = productoService.obtenerTodos();
        List<ProductoResponseDTO> response = productoService.convertirListaAResponseDTO(productos);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/productos/{id}
     * Obtiene un producto por su ID.
     * 
     * @param id El ID del producto a buscar
     * @return El producto encontrado como ProductoResponseDTO
     */
    @Operation(
        summary = "Obtener producto por ID",
        description = "Busca y retorna un producto específico según su identificador único"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Producto encontrado exitosamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado con el ID especificado"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(
            @Parameter(description = "ID del producto a buscar", required = true, example = "1")
            @PathVariable Long id) {
        Producto producto = productoService.obtenerPorId(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        ProductoResponseDTO response = productoService.convertirEntidadAResponseDTO(producto);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/productos/categoria/{categoria}
     * Filtra productos por categoría.
     * 
     * @param categoria La categoría por la cual filtrar
     * @return Lista de productos de la categoría especificada
     */
    @Operation(
        summary = "Filtrar productos por categoría",
        description = "Obtiene todos los productos que pertenecen a una categoría específica"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de productos filtrada exitosamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class))
        )
    })
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerPorCategoria(
            @Parameter(description = "Categoría del producto", required = true, example = "ELECTRONICA")
            @PathVariable Categoria categoria) {
        List<Producto> productos = productoService.obtenerPorCategoria(categoria);
        List<ProductoResponseDTO> response = productoService.convertirListaAResponseDTO(productos);
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/productos
     * Crea un nuevo producto en el sistema.
     * 
     * @param productoDTO Los datos del producto a crear (validados)
     * @return El producto creado con código 201 (Created)
     */
    @Operation(
        summary = "Crear un nuevo producto",
        description = "Crea un nuevo producto en el sistema con los datos proporcionados. Todos los campos son validados."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Producto creado exitosamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos - errores de validación"
        )
    })
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Datos del producto a crear",
                required = true
            )
            @Valid @RequestBody ProductoDTO productoDTO) {
        Producto producto = productoService.convertirDTOAEntidad(productoDTO);
        Producto productoGuardado = productoService.crearProducto(producto);
        ProductoResponseDTO response = productoService.convertirEntidadAResponseDTO(productoGuardado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * PUT /api/productos/{id}
     * Actualiza completamente un producto existente.
     * 
     * @param id El ID del producto a actualizar
     * @param productoDTO Los nuevos datos del producto (validados)
     * @return El producto actualizado
     */
    @Operation(
        summary = "Actualizar producto completo",
        description = "Actualiza todos los campos de un producto existente. Requiere enviar todos los datos del producto."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Producto actualizado exitosamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(
            @Parameter(description = "ID del producto a actualizar", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Nuevos datos del producto",
                required = true
            )
            @Valid @RequestBody ProductoDTO productoDTO) {
        Producto producto = productoService.convertirDTOAEntidad(productoDTO);
        Producto productoActualizado = productoService.actualizarProducto(id, producto);
        ProductoResponseDTO response = productoService.convertirEntidadAResponseDTO(productoActualizado);
        return ResponseEntity.ok(response);
    }

    /**
     * PATCH /api/productos/{id}/stock
     * Actualiza únicamente el stock de un producto.
     * 
     * @param id El ID del producto
     * @param stockDTO El nuevo valor del stock (validado)
     * @return El producto con el stock actualizado
     */
    @Operation(
        summary = "Actualizar stock del producto",
        description = "Actualiza únicamente el stock de un producto sin modificar sus demás atributos"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Stock actualizado exitosamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Valor de stock inválido"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado"
        )
    })
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductoResponseDTO> actualizarStock(
            @Parameter(description = "ID del producto", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Nuevo valor de stock",
                required = true
            )
            @Valid @RequestBody ActualizarStockDTO stockDTO) {
        Producto productoActualizado = productoService.actualizarStock(id, stockDTO.getStock());
        ProductoResponseDTO response = productoService.convertirEntidadAResponseDTO(productoActualizado);
        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /api/productos/{id}
     * Elimina un producto del sistema.
     * 
     * @param id El ID del producto a eliminar
     * @return Respuesta sin contenido con código 204 (No Content)
     */
    @Operation(
        summary = "Eliminar producto",
        description = "Elimina permanentemente un producto del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Producto eliminado exitosamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @Parameter(description = "ID del producto a eliminar", required = true, example = "1")
            @PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
