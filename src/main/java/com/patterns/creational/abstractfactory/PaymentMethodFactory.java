package com.patterns.creational.abstractfactory;

/**
 * Representa una Fábrica Concreta (Concrete Factory) para crear objetos de tipo PaymentMethod.
 * Esta clase implementa la interfaz AbstractFactory y es responsable de instanciar
 * los productos concretos de la familia de métodos de pago (Credit, Debit).
 */
public class PaymentMethodFactory implements AbstractFactory<PaymentMethod> {

    /**
     * Crea una instancia de un Producto Concreto (Credit o Debit) que implementa la
     * interfaz de Producto Abstracto (PaymentMethod).
     * La decisión sobre qué objeto crear se basa en el parámetro 'type'.
     *
     * @param type El tipo de método de pago a crear (ej. "CREDIT", "DEBIT").
     * @return Un objeto del método de pago solicitado.
     *         Nota: En una implementación real, sería preferible lanzar una excepción
     *         (ej. IllegalArgumentException) si el tipo no es válido, en lugar de devolver null.
     */
    @Override
    public PaymentMethod create(String type) {
        if("CREDIT".equals(type)){
            return new Credit();
        } else if("DEBIT".equals(type)){
            return new Debit();
        }
        return null;
    }
}
