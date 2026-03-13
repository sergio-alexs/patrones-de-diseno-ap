package com.patterns.structural.bridge;

/**
 * Representa una "Abstracción Refinada" (Refined Abstraction).
 * Extiende la "Abstracción" base (CreditCard) y proporciona una variante
 * o implementación específica de la lógica de alto nivel.
 */
public class ClassicCreditCard extends CreditCard {

    /**
     * Constructor que pasa el objeto "Implementador" a la clase padre (la Abstracción).
     * @param tarjeta La implementación concreta que se usará para realizar el pago.
     */
    public ClassicCreditCard(ICreditCard tarjeta){
        super(tarjeta);
    }

    /**
     * Implementación del método de pago para esta abstracción refinada.
     * En este caso, simplemente delega la llamada directamente al implementador
     * a través del puente.
     */
    @Override
    public void realizarPago() {
        tarjeta.realizarPago();
    }
}
