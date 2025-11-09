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

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de productos.
 * Expone endpoints para operaciones CRUD y consultas.
 */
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
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id) {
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
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerPorCategoria(@PathVariable Categoria categoria) {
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
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(@Valid @RequestBody ProductoDTO productoDTO) {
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
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(
            @PathVariable Long id,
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
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductoResponseDTO> actualizarStock(
            @PathVariable Long id,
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
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
