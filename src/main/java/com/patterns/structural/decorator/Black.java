package com.patterns.structural.decorator;

/**
 * Representa otro "Componente Concreto" (Concrete Component).
 * Al igual que Gold, es una clase base a la que se le pueden añadir
 * responsabilidades adicionales.
 */
public class Black implements Credit {

    /**
     * Implementación base de la operación para este componente.
     */
    @Override
    public void showCredit() {
        System.out.println("El crédito es de 1.000.000");
    }
}
