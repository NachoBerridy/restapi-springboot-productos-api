package com.utn.productos_api.exception;

/**
 * Excepción personalizada que se lanza cuando se intenta reducir el stock por debajo de 0.
 */
public class StockInsuficienteException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado.
     * 
     * @param mensaje El mensaje de error
     */
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor que recibe el ID del producto y el stock disponible.
     * 
     * @param productoId El ID del producto
     * @param stockDisponible El stock actual disponible
     * @param stockSolicitado El stock que se intentó reducir
     */
    public StockInsuficienteException(Long productoId, Integer stockDisponible, Integer stockSolicitado) {
        super(String.format("Stock insuficiente para el producto ID: %d. Stock disponible: %d, Stock solicitado: %d",
                productoId, stockDisponible, stockSolicitado));
    }
}
