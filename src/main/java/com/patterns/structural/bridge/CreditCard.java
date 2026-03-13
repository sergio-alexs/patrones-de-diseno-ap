package com.patterns.structural.bridge;

/**
 * Representa la "Abstracción" (Abstraction).
 * Mantiene una referencia a un objeto de tipo "Implementador" (ICreditCard),
 * que es el puente (Bridge) hacia la implementación concreta.
 * Define la interfaz de alto nivel que utilizarán los clientes.
 * El trabajo real es delegado al objeto implementador.
 */
public abstract class CreditCard {

    protected ICreditCard tarjeta; // El "puente" hacia la implementación.

    /**
     * Constructor que establece el puente.
     * @param tarjeta Una instancia de un "Implementador Concreto".
     */
    protected CreditCard(ICreditCard tarjeta){
        this.tarjeta = tarjeta;
    }

    /**
     * Define el método abstracto que las "Abstracciones Refinadas" pueden usar o extender.
     * La lógica de este método normalmente delegará la llamada al implementador.
     */
    public abstract void realizarPago();
}
