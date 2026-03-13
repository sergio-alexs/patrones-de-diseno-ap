package com.patterns.structural.adapter;

/**
 * Esta clase actúa como el "Cliente" (Client) en el contexto del patrón Adapter.
 * Implementa la interfaz "Objetivo" (Payment) y decide cuándo utilizar el "Adaptador" (Adapter).
 * Su lógica interna determina si un tipo de pago puede manejarse directamente o
 * si necesita ser "traducido" a través del adaptador.
 */
public class CreditCard implements Payment {

    Adapter adapter;

    /**
     * Implementación del método de pago.
     * @param type El tipo de tarjeta que se usará para el pago.
     */
    @Override
    public void pay(String type) {
        if(type.equals("classic")){
            // Para "classic", no se necesita adaptador. Se maneja directamente.
            System.out.println("Tarjeta Classic:  Pagando Sin ningun tipo de Seguridad");
        } else if(type.equals("gold")){
            // Para "gold", se crea un Adaptador específico para tarjetas Gold
            // y se delega la operación de pago.
            adapter = new Adapter("gold");
            adapter.pay("gold");
        } else if (type.equals("black")){
            // Para "black", se crea un Adaptador específico para tarjetas Black
            // y se delega la operación de pago.
            adapter = new Adapter("black");
            adapter.pay("black");
        } else {
            System.out.println("No se puede hacer el pago - No se reconoce esa tarjeta");
        }
    }
}
