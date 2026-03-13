package com.patterns.structural.adapter;

/**
 * Representa una clase "Adaptada Concreta" (Concrete Adaptee).
 * Implementa la interfaz "Incompatible" (Secure), pero el cliente no puede
 * interactuar con ella directamente. Esta es una de las clases que el
 * Adaptador envolverá.
 */
public class GoldCreditCard implements Secure {
    /**
     * Esta clase solo necesita implementar el pago de Nivel Z,
     * por lo que este método de la interfaz se deja vacío.
     */
    @Override
    public void payWithSecureLevelA() {
        // No implementado para esta clase.
    }

    /**
     * Implementación específica del pago seguro para la tarjeta Gold.
     */
    @Override
    public void payWithSecureLevelZ() {
        System.out.println("Tarjeta Gold: Pagando con Seguridad BAJA nivel Z");
    }
}
