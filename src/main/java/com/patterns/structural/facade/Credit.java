package com.patterns.structural.facade;

/**
 * Define una interfaz común para varias partes del subsistema complejo.
 * En este caso, todas las clases de crédito (Gold, Silver, Black) la implementan.
 * Esto no es un requisito estricto del patrón Facade, pero ayuda a organizar
 * el código del subsistema.
 */
public interface Credit {

    /**
     * Muestra la información del crédito específico.
     */
    void showCredit();
}
