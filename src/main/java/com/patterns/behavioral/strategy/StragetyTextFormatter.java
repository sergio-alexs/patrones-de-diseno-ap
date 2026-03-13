package com.patterns.behavioral.strategy;

/**
 * Representa la interfaz "Estrategia" (Strategy).
 * (Nota: el nombre de la interfaz tiene una errata, debería ser "StrategyTextFormatter").
 * Define una operación común para todos los algoritmos soportados. El "Contexto"
 * usará esta interfaz para llamar al algoritmo definido por una "Estrategia Concreta".
 */
public interface StragetyTextFormatter {

    /**
     * Define el algoritmo a ejecutar. Cada estrategia concreta proporcionará
     * una implementación diferente.
     * @param text El texto al que se le aplicará el formato.
     */
    void format(String text);
}
