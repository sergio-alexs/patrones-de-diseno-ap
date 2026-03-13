package com.patterns.behavioral.command;

/**
 * Representa otro "Comando Concreto" (Concrete Command).
 * Encapsula la acción de desactivar la tarjeta, asociándola con el "Receptor"
 * (CreditCard) que sabe cómo realizar la operación.
 */
public class CreditCardDesactivateCommand implements Command {

    CreditCard creditCard;

    /**
     * El constructor recibe el Receptor que ejecutará la acción.
     * @param creditCard El objeto Receptor.
     */
    public CreditCardDesactivateCommand(CreditCard creditCard){
        this.creditCard = creditCard;
    }

    /**
     * La implementación del método execute.
     * Invoca los métodos necesarios en el Receptor para completar la acción de desactivación.
     */
    @Override
    public void execute() {
        creditCard.desactivate();
        creditCard.sendSMSToCustomerDesactivate();
    }
}
