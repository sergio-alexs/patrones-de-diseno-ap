package com.patterns.structural.adapter;

/**
 * Representa otra clase "Adaptada Concreta" (Concrete Adaptee).
 * Al igual que GoldCreditCard, implementa la interfaz "Incompatible" (Secure)
 * y será envuelta por el Adaptador para que el cliente pueda usarla.
 */
public class BlackCreditCard implements Secure {

    /**
     * Implementación específica del pago seguro para la tarjeta Black.
     */
    @Override
    public void payWithSecureLevelA() {
        System.out.println("Tarjeta Black: Pagando con Seguridad ALTA nivel A");
    }

    /**
     * Esta clase solo necesita implementar el pago de Nivel A,
     * por lo que este método de la interfaz se deja vacío.
     */
    @Override
    public void payWithSecureLevelZ() {
        // No implementado para esta clase.
    }
}
