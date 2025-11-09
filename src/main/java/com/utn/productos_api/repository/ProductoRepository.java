package com.utn.productos_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utn.productos_api.model.Categoria;
import com.utn.productos_api.model.Producto;

/**
 * Repositorio para la entidad Producto.
 * Proporciona operaciones CRUD y consultas personalizadas.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Busca productos por categoría.
     * 
     * @param categoria La categoría por la cual filtrar los productos
     * @return Lista de productos que pertenecen a la categoría especificada
     */
    List<Producto> findByCategoria(Categoria categoria);
}
