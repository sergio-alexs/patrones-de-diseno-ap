package com.patterns.behavioral.templatemethod;

/**
 * Representa otra "Clase Concreta" (Concrete Class).
 * Implementa los pasos del algoritmo para pagos con Visa.
 */
public class Visa extends Payment{

    /**
     * Implementación específica del paso 'initialize' para Visa.
     */
    @Override
    void initialize() {
        System.out.println("Inicializando el pago con Visa...");
    }

    /**
     * Implementación específica del paso 'startPayment' para Visa.
     */
    @Override
    void startPayment() {
        System.out.println("Realizando el pago con Visa...");
    }

    /**
     * Implementación específica del paso 'endPayment' para Visa.
     */
    @Override
    void endPayment() {
        System.out.println("Finalizado el pago a través de los servidores de Visa.");
    }
}
