package com.patterns.creational.abstractfactory;

/**
 * Representa la interfaz de un Producto Abstracto (Abstract Product).
 * En este caso, define las características comunes que debe tener cualquier tipo de tarjeta.
 * Las clases que implementen esta interfaz serán los Productos Concretos (Concrete Product)
 * que las fábricas deberán crear.
 */
public interface Card {

    /**
     * Devuelve el tipo de la tarjeta (ej. "VISA").
     * @return Un String representando el tipo de tarjeta.
     */
    String getCardType();

    /**
     * Devuelve el número de la tarjeta.
     * @return Un String con el número de la tarjeta.
     */
    String getCardNumber();
}
