package com.patterns.structural.decorator;

/**
 * Representa un "Decorador Concreto" (Concrete Decorator).
 * Extiende al decorador base y añade una nueva funcionalidad, en este caso,
 * la configuración para pagos internacionales.
 */
public class InternationalPaymentDecorator extends CreditDecorator {

    public InternationalPaymentDecorator(Credit decoratedCredit) {
        super(decoratedCredit);
    }

    /**
     * Sobrescribe el método de la interfaz.
     * Primero, delega la llamada al objeto envuelto (para ejecutar la acción original)
     * y luego añade su propia funcionalidad.
     */
    @Override
    public void showCredit() {
        decoratedCredit.showCredit();
        configInternationalPayment();
    }

    /**
     * Este es el nuevo comportamiento que añade este decorador.
     */
    private void configInternationalPayment(){
        System.out.println("La tarjeta ha sido configurada para hacer pagos internacionales");
    }
}
