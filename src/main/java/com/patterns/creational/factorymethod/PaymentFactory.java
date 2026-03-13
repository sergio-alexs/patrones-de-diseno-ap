package com.patterns.creational.factorymethod;

/**
 * Representa la "Fábrica" (Factory) o "Creador" (Creator).
 * Su responsabilidad es crear objetos de tipo "Producto" (Payment).
 * Centraliza la lógica de creación y desacopla al cliente de la implementación
 * de los productos concretos (GooglePayment, CardPayment).
 */
public class PaymentFactory {

    /**
     * Este es el "Método de Fábrica" (Factory Method). Es estático en este ejemplo
     * para un acceso más sencillo.
     * Recibe un tipo de pago y devuelve la instancia del producto concreto correspondiente.
     *
     * @param typePayment Enum que especifica el tipo de producto a crear.
     * @return Una instancia de un objeto que implementa la interfaz Payment.
     *         Nota: En una implementación real, para el caso 'default' a menudo es
     *         preferible lanzar una excepción (ej. IllegalArgumentException) en lugar
     *         de devolver un valor por defecto.
     */
    public static Payment buildPayment(TypePayment typePayment){
        switch (typePayment){
            case GOOGLEPAY:
                return new GooglePayment();
            case CARD:
                return new CardPayment();
            default:
                return new CardPayment();
        }
    }
}
