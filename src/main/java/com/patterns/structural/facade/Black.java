package com.patterns.structural.facade;

/**
 * Representa una tercera clase del "Subsistema" complejo.
 * Al igual que las otras clases de crédito, su complejidad está oculta
 * detrás de la "Fachada" (Facade).
 */
public class Black implements Credit {

    @Override
    public void showCredit() {
        System.out.println("La tarjeta Black tiene un Crédito de 1.000.000");
    }
}
