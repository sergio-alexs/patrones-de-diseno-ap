package com.patterns.behavioral.chainofresponsibility;

/**
 * Esta clase actúa como el "Cliente" en el patrón Chain of Responsibility.
 * Aunque su nombre es 'Tarjeta' y curiosamente implementa la interfaz del manejador,
 * su verdadera responsabilidad aquí es construir la cadena de manejadores y
 * luego iniciar la petición.
 */
public class Tarjeta implements ApproveLoanChain {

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
     * Este método construye la cadena de responsabilidad y pasa la solicitud
     * al primer eslabón.
     * @param totalLoan El monto del préstamo solicitado que se pasará a la cadena.
     */
    @Override
    public void crediCardRequest(int totalLoan) {
        // Se crea el primer eslabón de la cadena (Gold).
        Gold gold = new Gold();
        this.setNext(gold);

        // Se crea el segundo eslabón (Platinium) y se enlaza después de Gold.
        Platinium platinium = new Platinium();
        gold.setNext(platinium);

        // Se crea el último eslabón (Black) y se enlaza después de Platinium.
        Black black = new Black();
        platinium.setNext(black);

        // Se pasa la solicitud al primer manejador de la cadena.
        next.crediCardRequest(totalLoan);
    }
}
