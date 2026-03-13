package com.patterns.behavioral.templatemethod;

/**
 * Representa la "Clase Abstracta" (Abstract Class) en el patrón Template Method.
 * Contiene el "método plantilla" (template method) y define los pasos abstractos
 * que las subclases concretas deben implementar.
 */
public abstract class Payment {

    /**
     * Paso abstracto del algoritmo. Su implementación se delega a las subclases.
     */
    abstract void initialize();

    /**
     * Otro paso abstracto del algoritmo.
     */
    abstract void startPayment();

    /**
     * Y otro paso abstracto del algoritmo.
     */
    abstract void endPayment();

    /**
     * Este es el "Método Plantilla" (Template Method).
     * Define el esqueleto del algoritmo en términos de una secuencia de pasos.
     * Es 'final' para que las subclases no puedan sobrescribir la estructura
     * del algoritmo, solo los pasos individuales.
     */
    public final void makePayment(){
        initialize();
        startPayment();
        endPayment();
    }
}
