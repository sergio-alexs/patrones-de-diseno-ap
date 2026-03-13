package com.patterns.behavioral.strategy;

/**
 * Representa una "Estrategia Concreta" (Concrete Strategy).
 * Implementa un algoritmo específico: convertir el texto a mayúsculas.
 */
public class CapitalStrategyTextFormatter implements StragetyTextFormatter {

    /**
     * Implementación del algoritmo para esta estrategia.
     * @param text El texto a formatear.
     */
    @Override
    public void format(String text) {
        System.out.println("Texto en Mayúsculas: " + text.toUpperCase());
    }
}
