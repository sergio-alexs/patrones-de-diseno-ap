package com.patterns.structural.decorator;

/**
 * Representa la clase "Decorador" base (Base Decorator).
 * Esta clase sigue la misma interfaz que los componentes que decora.
 * Su propósito principal es mantener una referencia al objeto componente que envuelve.
 * La implementación de los métodos del componente puede ser delegada al objeto envuelto.
 * Las clases "Decorador Concreto" heredarán de esta.
 */
public class CreditDecorator implements Credit {

    // Referencia al componente envuelto (puede ser un componente concreto o otro decorador).
    protected Credit decoratedCredit;

    /**
     * Constructor que recibe el componente a decorar.
     * @param decoratedCredit El objeto Credit (Componente) que será envuelto.
     */
    public CreditDecorator(Credit decoratedCredit){
        this.decoratedCredit = decoratedCredit;
    }

    /**
     * Implementación del método de la interfaz Component.
     * La lógica por defecto es delegar la llamada al componente envuelto.
     * Los decoradores concretos añadirán su propio comportamiento antes o después
     * de esta llamada.
     */
    @Override
    public void showCredit() {
        decoratedCredit.showCredit();
    }
}
