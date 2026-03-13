package com.patterns.structural.decorator;

/**
 * Representa la interfaz del "Componente" (Component).
 * Define la interfaz común tanto para el objeto original que vamos a decorar
 * ("Componente Concreto") como para los decoradores.
 * Esto permite que los decoradores se puedan apilar y tratar de forma uniforme.
 */
public interface Credit {

    /**
     * Define una operación que será implementada por el componente concreto
     * y que podrá ser extendida por los decoradores.
     */
    void showCredit();
}
