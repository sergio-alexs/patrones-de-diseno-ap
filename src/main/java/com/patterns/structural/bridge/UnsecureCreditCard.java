package com.patterns.structural.bridge;

/**
 * Representa un "Implementador Concreto" (Concrete Implementor).
 * Proporciona una implementación específica de la interfaz ICreditCard,
 * en este caso, para un pago sin medidas de seguridad.
 */
public class UnsecureCreditCard implements ICreditCard {

    /**
     * Implementación del pago sin seguridad.
     */
    @Override
    public void realizarPago() {
        System.out.println("Pago realizado SIN SEGURIDAD");
    }
}
