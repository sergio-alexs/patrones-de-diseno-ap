package com.patterns.creational.abstractfactory;

/**
 * Representa un Producto Concreto (Concrete Product).
 * Implementa la interfaz de Producto Abstracto (Card) para definir
 * una tarjeta de tipo "MasterCard".
 */
public class MasterCard implements Card {

    /**
     * Devuelve el tipo de la tarjeta.
     * @return Un String con el valor "MASTERCARD".
     */
    @Override
    public String getCardType() {
        return "MASTERCARD";
    }

    /**
     * Devuelve el número de la tarjeta de ejemplo.
     * @return Un String con el número de tarjeta ficticio.
     */
    @Override
    public String getCardNumber() {
        return "0000 0000 MAST CARD";
    }
}
