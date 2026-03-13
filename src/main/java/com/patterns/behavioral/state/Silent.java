package com.patterns.behavioral.state;

/**
 * Representa un "Estado Concreto" (Concrete State).
 * Implementa el comportamiento asociado al estado de "Silencio".
 */
public class Silent implements MobileAlertState {

    /**
     * Implementación específica de la alerta para el estado de Silencio.
     * @param context La referencia al objeto Contexto.
     */
    @Override
    public void alert(MobileAlertStateContext context) {
        System.out.println("Está en silencio... pantalla iluminada...");
    }
}
