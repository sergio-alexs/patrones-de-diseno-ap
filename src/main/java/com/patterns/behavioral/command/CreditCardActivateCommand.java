package com.patterns.behavioral.command;

/**
 * Representa un "Comando Concreto" (Concrete Command).
 * Implementa la interfaz Command y encapsula una acción específica (activar la tarjeta)
 * junto con el "Receptor" (CreditCard) que la llevará a cabo.
 */
public class CreditCardActivateCommand implements Command {

    CreditCard creditCard;

    /**
     * El constructor recibe el Receptor que ejecutará la acción.
     * @param creditCard El objeto Receptor.
     */
    public CreditCardActivateCommand(CreditCard creditCard){
        this.creditCard = creditCard;
    }

    /**
     * La implementación del método execute.
     * Invoca los métodos necesarios en el Receptor para completar la acción de activación.
     */
    @Override
    public void execute() {
        creditCard.sendPinNumberToCustomer();
        creditCard.activate();
        creditCard.sendSMSToCustomerActivate();
    }
}
