package com.patterns.behavioral.visitor;

/**
 * Representa un "Elemento Concreto" (Concrete Element).
 * Implementa el método 'accept' para permitir que un visitante opere sobre él.
 */
public class OfertaGasolina implements OfertaElement {

    /**
     * Implementación del método accept.
     * Llama al método 'visit' del visitante que corresponde a su propio tipo.
     * Esto es lo que permite la técnica de "Double Dispatch".
     * @param visitor El visitante que operará sobre este elemento.
     */
    @Override
    public void accept(CreditCardVisitor visitor) {
        visitor.ofertaGasolina(this);
    }
}
