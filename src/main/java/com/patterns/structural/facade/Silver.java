package com.patterns.structural.facade;

/**
 * Representa otra clase del "Subsistema" complejo.
 * El cliente no interactúa directamente con esta clase. La "Fachada" (Facade)
 * se encarga de interactuar con ella para proveer una interfaz simplificada.
 */
public class Silver implements Credit {

    @Override
    public void showCredit() {
        System.out.println("La tarjeta Silver tiene un Crédito de 200.000");
    }
}
