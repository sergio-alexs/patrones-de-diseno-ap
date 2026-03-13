package com.patterns.creational.factorymethod;

/**
 * Representa otro "Producto Concreto" (Concrete Product).
 * Implementa la interfaz Payment para definir el comportamiento
 * específico de un pago con Google Pay.
 */
public class GooglePayment implements Payment {

    /**
     * Implementación del método de pago para Google Pay.
     * En este ejemplo, simplemente imprime un mensaje en la consola.
     */
    @Override
    public void doPayment() {
        System.out.println("Pagando con Google Payment");
    }
}
