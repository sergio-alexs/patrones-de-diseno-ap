package com.patterns.creational.abstractfactory;

/**
 * Representa un Producto Concreto (Concrete Product).
 * Implementa la interfaz de Producto Abstracto (PaymentMethod) para definir
 * un método de pago de tipo "Débito".
 */
public class Debit implements PaymentMethod {

    /**
     * Implementación específica del método de pago para Débito.
     * @return Un String que confirma que el pago se ha realizado a débito.
     */
    @Override
    public String doPayment() {
        return "Pago a Débito";
    }
}
