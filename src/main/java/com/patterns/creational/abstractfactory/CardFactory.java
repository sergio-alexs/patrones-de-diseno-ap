package com.patterns.creational.abstractfactory;

/**
 * Representa una Fábrica Concreta (Concrete Factory) para crear objetos de tipo Card.
 * Esta clase implementa la interfaz AbstractFactory y es responsable de instanciar
 * los productos concretos de la familia de las tarjetas (Visa, MasterCard).
 */
public class CardFactory implements AbstractFactory<Card> {

    /**
     * Crea una instancia de un Producto Concreto (Visa o MasterCard) que implementa la
     * interfaz de Producto Abstracto (Card).
     * La decisión sobre qué objeto crear se basa en el parámetro 'type'.
     *
     * @param type El tipo de tarjeta a crear (ej. "VISA", "MASTERCARD").
     * @return Un objeto de la tarjeta solicitada.
     *         Nota: En una implementación real, sería preferible lanzar una excepción
     *         (ej. IllegalArgumentException) si el tipo no es válido, en lugar de devolver null.
     */
    @Override
    public Card create(String type) {
        if("VISA".equals(type)){
            return new Visa();
        }else if ("MASTERCARD".equals(type)){
            return new MasterCard();
        }
        return null;
    }
}
