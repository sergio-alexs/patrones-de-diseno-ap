package com.patterns.structural.facade;

/**
 * Representa una clase del "Subsistema" complejo.
 * El cliente no interactúa directamente con esta clase, sino que lo hace
 * a través de la "Fachada" (Facade), que simplifica su uso.
 */
public class Gold implements Credit {

    @Override
    public void showCredit() {
        System.out.println("La tarjeta Gold tiene un Crédito de 5.000");
    }
}
