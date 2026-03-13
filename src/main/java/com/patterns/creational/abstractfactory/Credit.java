package com.patterns.creational.abstractfactory;

/**
 * Representa un Producto Concreto (Concrete Product).
 * Implementa la interfaz de Producto Abstracto (PaymentMethod) para definir
 * un método de pago de tipo "Crédito".
 */
public class Credit implements PaymentMethod {

    /**
     * Implementación específica del método de pago para Crédito.
     * @return Un String que confirma que el pago se ha realizado a crédito.
     */
    @Override
    public String doPayment() {
        return "Pago a Crédito";
    }
}
