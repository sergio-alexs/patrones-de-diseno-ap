package com.patterns.structural.decorator;

/**
 * Representa otro "Decorador Concreto" (Concrete Decorator).
 * Extiende al decorador base y añade la funcionalidad de configurar
 * la seguridad de la tarjeta.
 */
public class SecureDecorator extends CreditDecorator {

    public SecureDecorator(Credit decoratedCredit) {
        super(decoratedCredit);
    }

    /**
     * Sobrescribe el método de la interfaz.
     * Delega la llamada al objeto envuelto y después añade su propia funcionalidad.
     */
    @Override
    public void showCredit() {
        decoratedCredit.showCredit();
        configSecure();
    }

    /**
     * El nuevo comportamiento añadido por este decorador: configurar la seguridad.
     */
    private void configSecure(){
        System.out.println("La tarjeta ha sido configurada con Seguridad Máxima");
    }
}
