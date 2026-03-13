package com.patterns.behavioral.visitor;

/**
 * Representa un "Visitante Concreto" (Concrete Visitor).
 * Implementa una operación específica que se puede aplicar a los elementos.
 * En este caso, define los descuentos de las ofertas para los clientes
 * con tarjeta de crédito "Black".
 */
public class BlackCreditCardVisitor implements CreditCardVisitor {

    /**
     * Define la lógica del descuento en gasolina para la tarjeta Black.
     * @param ofertaGasolina El elemento que está siendo visitado.
     */
    @Override
    public void ofertaGasolina(OfertaGasolina ofertaGasolina) {
        System.out.println("Descuento del 10% en gasolina por tener tu tarjeta Black.");
    }

    /**
     * Define la lógica del descuento en vuelos para la tarjeta Black.
     * @param ofertaVuelos El elemento que está siendo visitado.
     */
    @Override
    public void ofertaVuelos(OfertaVuelos ofertaVuelos) {
        System.out.println("Descuento del 25% en vuelos por tener tu tarjeta Black.");
    }
}
