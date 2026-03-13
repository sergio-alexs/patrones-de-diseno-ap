package com.patterns.behavioral.state;

/**
 * Representa un "Estado Concreto" (Concrete State).
 * Implementa el comportamiento asociado al estado de "Sonido".
 */
public class Sound implements MobileAlertState {

    /**
     * Implementación específica de la alerta para el estado de Sonido.
     * En una implementación más compleja, este método también podría
     * cambiar el estado del contexto, por ejemplo:
     * context.setState(new Silent());
     * @param context La referencia al objeto Contexto.
     */
    @Override
    public void alert(MobileAlertStateContext context) {
        System.out.println("Está sonando... Ring...Ring...");
    }
}
