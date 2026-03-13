package com.patterns.behavioral.chainofresponsibility;

/**
 * Representa un "Manejador Concreto" (Concrete Handler).
 * Este es un eslabón de la cadena que puede procesar solicitudes.
 */
public class Gold implements ApproveLoanChain {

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
     * Procesa la solicitud de tarjeta de crédito.
     * Si el monto es menor o igual a 10,000, este manejador procesa la solicitud.
     * De lo contrario, la pasa al siguiente manejador en la cadena.
     * @param totalLoan El monto del préstamo solicitado.
     */
    @Override
    public void crediCardRequest(int totalLoan) {
        if(totalLoan <= 10000){
            System.out.println("Esta solicitud de tarjeta de crédito la maneja la clase Gold");
        } else {
            next.crediCardRequest(totalLoan);
        }
    }
}
