package com.patterns.creational.factorymethod;

/**
 * Enumeración que define los tipos de pago soportados.
 * Se utiliza como parámetro para el "Método de Fábrica" (Factory Method)
 * para decidir qué "Producto Concreto" (Concrete Product) debe ser instanciado.
 */
public enum TypePayment {
    /**
     * Identificador para el pago con tarjeta.
     */
    CARD,

    /**
     * Identificador para el pago con Google Pay.
     */
    GOOGLEPAY
}
