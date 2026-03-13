package com.patterns.behavioral.command;

/**
 * Representa el "Receptor" (Receiver).
 * Contiene la lógica de negocio real. Sabe cómo realizar las operaciones
 * necesarias para llevar a cabo una solicitud. Cualquier clase puede actuar
 * como un Receptor.
 */
public class CreditCard {

    /**
     * Simula el envío del PIN al cliente.
     */
    public void sendPinNumberToCustomer(){
        System.out.println("El pin number ha sido enviado al cliente.");
    }

    /**
     * Simula el envío de un SMS de activación.
     */
    public void sendSMSToCustomerActivate(){
        System.out.println("Enviado SMS al cliente informando que su tarjeta ha sido activada. Ponte en contacto si no la has recibido");
    }

    /**
     * Lógica de negocio para activar la tarjeta.
     */
    public void activate(){
        System.out.println("La tarjeta ha sido activada");
    }

    /**
     * Lógica de negocio para desactivar la tarjeta.
     */
    public void desactivate(){
        System.out.println("La tarjeta ha sido desactivada");
    }

    /**
     * Simula el envío de un SMS de desactivación.
     */
    public void sendSMSToCustomerDesactivate(){
        System.out.println("Enviado SMS al cliente informando de que su tarjeta ha sido desactivada");
    }
}
