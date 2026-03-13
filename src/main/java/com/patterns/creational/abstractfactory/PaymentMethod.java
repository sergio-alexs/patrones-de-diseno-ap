package com.patterns.creational.abstractfactory;

/**
 * Representa la interfaz de un Producto Abstracto (Abstract Product).
 * En este caso, define la operación común que debe tener cualquier método de pago.
 * Las clases que implementen esta interfaz serán los Productos Concretos (Concrete Product)
 * de la familia de métodos de pago.
 */
public interface PaymentMethod {

    /**
     * Realiza la operación de pago. La implementación concreta definirá
     * el comportamiento específico.
     *
     * @return Un String que confirma la acción de pago.
     */
    String doPayment();
}
