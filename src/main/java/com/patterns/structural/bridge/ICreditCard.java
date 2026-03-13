package com.patterns.structural.bridge;

/**
 * Representa la interfaz "Implementadora" (Implementor).
 * Define la interfaz para las clases de implementación. Esta interfaz no tiene
 * por qué corresponderse directamente con la interfaz de la "Abstracción".
 * La Abstracción contendrá una referencia a un objeto que implemente esta interfaz.
 */
public interface ICreditCard {

    /**
     * Define el método que las implementaciones concretas deben ejecutar.
     * En este caso, la acción de realizar un pago.
     */
    void realizarPago();
}
