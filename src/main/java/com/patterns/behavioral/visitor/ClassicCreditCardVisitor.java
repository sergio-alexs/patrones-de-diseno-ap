package com.patterns.behavioral.visitor;

/**
 * Representa otro "Visitante Concreto" (Concrete Visitor).
 * Implementa la operación de descuentos para clientes con tarjeta "Classic".
 */
public class ClassicCreditCardVisitor implements CreditCardVisitor {

    /**
     * Define la lógica del descuento en gasolina para la tarjeta Classic.
     * @param ofertaGasolina El elemento que está siendo visitado.
     */
    @Override
    public void ofertaGasolina(OfertaGasolina ofertaGasolina) {
        System.out.println("Descuento del 3% en Gasolina con tu tarjeta Clásica.");
    }

    /**
     * Define la lógica del descuento en vuelos para la tarjeta Classic.
     * @param ofertaVuelos El elemento que está siendo visitado.
     */
    @Override
    public void ofertaVuelos(OfertaVuelos ofertaVuelos) {
        System.out.println("Descuento del 5% en Vuelos con tu tarjeta Clásica.");
    }
}
