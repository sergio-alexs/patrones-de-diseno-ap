package com.patterns.structural.adapter;

/**
 * Representa la interfaz "Incompatible" o "Adaptada" (Adaptee).
 * Contiene los métodos que el cliente no puede usar directamente porque su
 * firma no coincide con la de la interfaz "Objetivo" (Target).
 * El "Adaptador" (Adaptador) se encargará de traducir las llamadas del
 * método del Target a los métodos de esta interfaz.
 */
public interface Secure {

    /**
     * Un método de pago con un nivel de seguridad específico (A).
     */
    void payWithSecureLevelA();

    /**
     * Otro método de pago con un nivel de seguridad diferente (Z).
     */
    void payWithSecureLevelZ();
}
