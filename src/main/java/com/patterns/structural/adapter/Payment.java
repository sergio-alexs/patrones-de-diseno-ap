package com.patterns.structural.adapter;

/**
 * Representa la interfaz "Objetivo" (Target).
 * Esta es la interfaz que el código cliente espera y utiliza. El objetivo del
 * patrón Adapter es hacer que clases con interfaces incompatibles (Adaptee)
 * puedan funcionar a través de esta interfaz.
 */
public interface Payment {

    /**
     * Define el método de pago que el cliente invocará.
     * @param type El tipo de pago a realizar (ej. "credit", "debit").
     */
    void pay(String type);
}
