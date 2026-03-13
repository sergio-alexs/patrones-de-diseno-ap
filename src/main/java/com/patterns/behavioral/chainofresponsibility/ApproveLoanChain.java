package com.patterns.behavioral.chainofresponsibility;

/**
 * Representa la interfaz del "Manejador" (Handler).
 * Define el contrato que todos los manejadores concretos de la cadena deben seguir.
 */
public interface ApproveLoanChain {

    /**
     * Establece el siguiente manejador en la cadena.
     * @param loan El siguiente objeto manejador.
     */
    void setNext(ApproveLoanChain loan);

    /**
     * Devuelve el siguiente manejador en la cadena.
     * @return El siguiente manejador.
     */
    ApproveLoanChain getNext();

    /**
     * Procesa la solicitud. Cada manejador concreto implementará la lógica
     * para decidir si puede manejar la solicitud o si debe pasarla
     * al siguiente en la cadena.
     * @param totalLoan El monto del préstamo a evaluar.
     */
    void crediCardRequest(int totalLoan);
}
