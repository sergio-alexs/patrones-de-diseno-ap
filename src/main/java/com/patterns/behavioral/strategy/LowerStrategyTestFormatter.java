package com.patterns.behavioral.strategy;

/**
 * Representa otra "Estrategia Concreta" (Concrete Strategy).
 * (Nota: el nombre de la clase tiene una errata, debería ser "LowerStrategyTextFormatter").
 * Implementa un algoritmo específico: convertir el texto a minúsculas.
 */
public class LowerStrategyTestFormatter implements StragetyTextFormatter {

    /**
     * Implementación del algoritmo para esta estrategia.
     * @param text El texto a formatear.
     */
    @Override
    public void format(String text) {
        System.out.println("Texto en Minúsculas: " + text.toLowerCase());
    }
}
