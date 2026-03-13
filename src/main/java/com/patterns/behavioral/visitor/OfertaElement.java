package com.patterns.behavioral.visitor;

/**
 * Representa la interfaz del "Elemento" (Element).
 * Declara un método 'accept' que toma al visitante como argumento.
 * Este método es el punto de entrada que permite a un visitante
 * externo operar sobre un elemento.
 */
public interface OfertaElement {

    /**
     * Acepta a un visitante.
     * La implementación de este método típicamente es una sola línea:
     * visitor.visit(this), lo que permite al visitante identificar el tipo
     * concreto del elemento (Double Dispatch).
     * @param visitor El objeto visitante que procesará este elemento.
     */
    void accept(CreditCardVisitor visitor);
}
