package com.patterns.behavioral.visitor;

/**
 * Representa la interfaz "Visitante" (Visitor).
 * Declara un conjunto de métodos 'visit', uno para cada tipo de "Elemento Concreto"
 * en la estructura de objetos. Esto permite ejecutar operaciones sobre los
 * elementos sin modificar sus clases.
 *
 * La firma de los métodos permite al visitante identificar la clase concreta del
 * elemento que está visitando (Double Dispatch).
 */
public interface CreditCardVisitor {

    /**
     * Define la operación a realizar sobre un elemento de tipo OfertaGasolina.
     * @param ofertaGasolina El elemento concreto que está siendo visitado.
     */
    void ofertaGasolina(OfertaGasolina ofertaGasolina);

    /**
     * Define la operación a realizar sobre un elemento de tipo OfertaVuelos.
     * @param ofertaVuelos El elemento concreto que está siendo visitado.
     */
    void ofertaVuelos(OfertaVuelos ofertaVuelos);
}
