package com.utn.productos_api.exception;

/**
 * Excepción personalizada que se lanza cuando no se encuentra un producto por su ID.
 */
public class ProductoNotFoundException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado.
     * 
     * @param mensaje El mensaje de error
     */
    public ProductoNotFoundException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor que recibe el ID del producto no encontrado.
     * 
     * @param id El ID del producto que no fue encontrado
     */
    public ProductoNotFoundException(Long id) {
        super("Producto no encontrado con ID: " + id);
    }
}
