package com.patterns.behavioral.chainofresponsibility;

/**
 * Representa un "Manejador Concreto" (Concrete Handler).
 * Este es el tercer y último eslabón de la cadena en esta implementación.
 */
public class Black implements ApproveLoanChain {

    private ApproveLoanChain next;

    @Override
    public void setNext(ApproveLoanChain loan) {
        next = loan;
    }

    @Override
    public ApproveLoanChain getNext() {
        return next;
    }

    /**
     * Procesa la solicitud.
     * Si el monto es mayor a 50,000, este manejador procesa la solicitud.
     * IMPORTANTE: Si no la procesa, intentará pasarla al siguiente, pero como
     * este es el final de la cadena, 'next' será nulo, causando un NullPointerException.
     * Una implementación más robusta manejaría este caso.
     * @param totalLoan El monto del préstamo solicitado.
     */
    @Override
    public void crediCardRequest(int totalLoan) {
        if(totalLoan > 50000){
            System.out.println("Esta solicitud de tarjeta de crédito la maneja la clase Black");
        } else {
            // En la cadena definida, esta línea nunca se alcanza para valores válidos (<=50000)
            // porque son manejados por los eslabones anteriores. Si llegara aquí, 'next' sería nulo.
            next.crediCardRequest(totalLoan);
        }
    }
}
