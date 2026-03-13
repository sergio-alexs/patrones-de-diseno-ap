package com.patterns.behavioral.visitor;

/**
 * Representa otro "Elemento Concreto" (Concrete Element).
 */
public class OfertaVuelos implements OfertaElement {

    /**
     * Implementación del método accept.
     * Llama al método 'visit' del visitante que corresponde a su propio tipo (OfertaVuelos).
     * @param visitor El visitante que operará sobre este elemento.
     */
    @Override
    public void accept(CreditCardVisitor visitor) {
        visitor.ofertaVuelos(this);
    }
}
