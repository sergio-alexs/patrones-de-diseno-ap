package com.patterns.structural.decorator;

/**
 * Representa un "Componente Concreto" (Concrete Component).
 * Es la clase base, el objeto original al que se le pueden añadir
 * responsabilidades adicionales mediante los decoradores.
 */
public class Gold implements Credit {

    /**
     * Implementación base de la operación. Muestra el estado inicial del objeto
     * antes de ser decorado.
     */
    @Override
    public void showCredit() {
        System.out.println("El crédito es de 50.000");
    }
}
