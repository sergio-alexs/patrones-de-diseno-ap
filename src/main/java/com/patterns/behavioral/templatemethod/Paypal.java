package com.patterns.behavioral.templatemethod;

/**
 * Representa una "Clase Concreta" (Concrete Class).
 * Implementa los pasos abstractos del algoritmo definidos en la clase padre
 * para un tipo de pago específico (PayPal).
 */
public class Paypal extends Payment{

    /**
     * Implementación específica del paso 'initialize' para PayPal.
     */
    @Override
    void initialize() {
        System.out.println("Inicializando el pago con Paypal...");
    }

    /**
     * Implementación específica del paso 'startPayment' para PayPal.
     */
    @Override
    void startPayment() {
        System.out.println("Realizando el pago con Paypal...");
    }

    /**
     * Implementación específica del paso 'endPayment' para PayPal.
     */
    @Override
    void endPayment() {
        System.out.println("Finalizado el pago a través de los servidores de Paypal.");
    }
}
