package com.utn.productos_api.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.utn.productos_api.dto.ProductoDTO;
import com.utn.productos_api.dto.ProductoResponseDTO;
import com.utn.productos_api.model.Categoria;
import com.utn.productos_api.model.Producto;
import com.utn.productos_api.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

/**
 * Servicio para la gestión de productos.
 * Contiene la lógica de negocio para las operaciones CRUD y funcionalidades adicionales.
 */
@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Crea un nuevo producto en el sistema.
     * 
     * @param producto El producto a crear
     * @return El producto guardado con su ID generado
     */
    @Transactional
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Obtiene todos los productos del sistema.
     * 
     * @return Lista con todos los productos
     */
    @Transactional(readOnly = true)
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    /**
     * Busca un producto por su ID.
     * 
     * @param id El ID del producto a buscar
     * @return Optional con el producto si existe, vacío si no
     */
    @Transactional(readOnly = true)
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    /**
     * Obtiene todos los productos de una categoría específica.
     * 
     * @param categoria La categoría por la cual filtrar
     * @return Lista de productos de la categoría especificada
     */
    @Transactional(readOnly = true)
    public List<Producto> obtenerPorCategoria(Categoria categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    /**
     * Actualiza un producto existente.
     * 
     * @param id El ID del producto a actualizar
     * @param productoActualizado Los nuevos datos del producto
     * @return El producto actualizado
     * @throws RuntimeException si el producto no existe (se reemplazará con excepción personalizada)
     */
    @Transactional
    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        // Validar que el producto existe
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        
        // Actualizar los campos
        productoExistente.setNombre(productoActualizado.getNombre());
        productoExistente.setDescripcion(productoActualizado.getDescripcion());
        productoExistente.setPrecio(productoActualizado.getPrecio());
        productoExistente.setStock(productoActualizado.getStock());
        productoExistente.setCategoria(productoActualizado.getCategoria());
        
        return productoRepository.save(productoExistente);
    }

    /**
     * Actualiza solo el stock de un producto.
     * 
     * @param id El ID del producto
     * @param nuevoStock El nuevo valor del stock
     * @return El producto con el stock actualizado
     * @throws RuntimeException si el producto no existe (se reemplazará con excepción personalizada)
     */
    @Transactional
    public Producto actualizarStock(Long id, Integer nuevoStock) {
        // Validar que el producto existe
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        
        // Actualizar solo el stock
        producto.setStock(nuevoStock);
        
        return productoRepository.save(producto);
    }

    /**
     * Elimina un producto del sistema.
     * 
     * @param id El ID del producto a eliminar
     * @throws RuntimeException si el producto no existe (se reemplazará con excepción personalizada)
     */
    @Transactional
    public void eliminarProducto(Long id) {
        // Validar que el producto existe antes de eliminar
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con ID: " + id);
        }
        
        productoRepository.deleteById(id);
    }

    // ==================== MÉTODOS DE MAPEO/CONVERSIÓN ====================

    /**
     * Convierte un ProductoDTO a una entidad Producto.
     * 
     * @param productoDTO El DTO a convertir
     * @return La entidad Producto
     */
    public Producto convertirDTOAEntidad(ProductoDTO productoDTO) {
        Producto producto = new Producto();
        producto.setNombre(productoDTO.getNombre());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setStock(productoDTO.getStock());
        producto.setCategoria(productoDTO.getCategoria());
        return producto;
    }

    /**
     * Convierte una entidad Producto a ProductoResponseDTO.
     * 
     * @param producto La entidad a convertir
     * @return El DTO de respuesta
     */
    public ProductoResponseDTO convertirEntidadAResponseDTO(Producto producto) {
        ProductoResponseDTO responseDTO = new ProductoResponseDTO();
        responseDTO.setId(producto.getId());
        responseDTO.setNombre(producto.getNombre());
        responseDTO.setDescripcion(producto.getDescripcion());
        responseDTO.setPrecio(producto.getPrecio());
        responseDTO.setStock(producto.getStock());
        responseDTO.setCategoria(producto.getCategoria());
        return responseDTO;
    }

    /**
     * Convierte una lista de Productos a lista de ProductoResponseDTO.
     * 
     * @param productos Lista de entidades a convertir
     * @return Lista de DTOs de respuesta
     */
    public List<ProductoResponseDTO> convertirListaAResponseDTO(List<Producto> productos) {
        return productos.stream()
                .map(this::convertirEntidadAResponseDTO)
                .collect(Collectors.toList());
    }
}
