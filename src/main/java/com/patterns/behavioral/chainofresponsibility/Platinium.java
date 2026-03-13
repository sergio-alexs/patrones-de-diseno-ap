package com.patterns.behavioral.chainofresponsibility;

/**
 * Representa un "Manejador Concreto" (Concrete Handler).
 * Este es el segundo eslabón de la cadena.
 */
public class Platinium implements ApproveLoanChain {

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
     * Si el monto está entre 10,001 y 50,000, este manejador procesa la solicitud.
     * De lo contrario, la pasa al siguiente manejador en la cadena.
     * @param totalLoan El monto del préstamo solicitado.
     */
    @Override
    public void crediCardRequest(int totalLoan) {
        if(totalLoan > 10000 && totalLoan <= 50000){
            System.out.println("Esta solicitud de tarjeta de crédito la maneja la clase Platinium");
        } else {
            next.crediCardRequest(totalLoan);
        }
    }
}
