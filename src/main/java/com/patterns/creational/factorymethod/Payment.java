package com.patterns.creational.factorymethod;

/**
 * Representa la interfaz del "Producto" (Product).
 * Define el contrato que todos los productos concretos (los diferentes tipos de pago)
 * deben seguir. La fábrica (Factory) se encargará de crear objetos que implementen
 * esta interfaz.
 */
public interface Payment {

    /**
     * Método que las clases de pago concretas (Concrete Product) deben implementar.
     * Define la acción específica que realiza el producto.
     */
    void doPayment();
}
