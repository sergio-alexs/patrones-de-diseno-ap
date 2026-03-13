package com.patterns.structural.bridge;

/**
 * Representa otro "Implementador Concreto" (Concrete Implementor).
 * Proporciona una implementación específica de la interfaz ICreditCard,
 * en este caso, para un pago con medidas de seguridad.
 */
public class SecureCreditCard implements ICreditCard {

    /**
     * Implementación del pago con seguridad.
     */
    @Override
    public void realizarPago() {
        System.out.println("Pago realizado CON SEGURIDAD");
    }
}
