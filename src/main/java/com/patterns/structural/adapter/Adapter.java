package com.patterns.structural.adapter;

/**
 * Representa la clase "Adaptador" (Adapter).
 * El propósito de esta clase es "traducir" la interfaz "Objetivo" (Payment)
 * a la interfaz "Incompatible" (Secure), permitiendo que colaboren.
 *
 * Implementa la interfaz que el cliente espera (Payment) y contiene una
 * instancia de la clase que necesita ser adaptada (Secure).
 */
public class Adapter implements Payment {

    // Referencia a un objeto de la interfaz "Incompatible" (Adaptee).
    Secure secureCreditCard;

    /**
     * Constructor del Adaptador.
     * Recibe un tipo y crea la instancia específica de la clase
     * "Adaptada Concreta" (Concrete Adaptee) que será envuelta.
     * @param type El tipo de tarjeta segura a adaptar ("black" o "gold").
     */
    public Adapter(String type){
        if(type.equals("black")){
            secureCreditCard = new BlackCreditCard();
        } else if(type.equals("gold")){
            secureCreditCard = new GoldCreditCard();
        }
    }

    /**
     * Implementación del método de la interfaz "Objetivo" (Target).
     * Aquí es donde ocurre la "traducción". La llamada a este método
     * se redirige a la llamada del método correspondiente en el objeto adaptado.
     * @param type El tipo de pago.
     */
    @Override
    public void pay(String type) {
        if (type.equals("black")) {
            secureCreditCard.payWithSecureLevelA();
        } else if (type.equals("gold")) {
            secureCreditCard.payWithSecureLevelZ();
        }
    }
}
