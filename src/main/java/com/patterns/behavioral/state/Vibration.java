package com.patterns.behavioral.state;

/**
 * Representa un "Estado Concreto" (Concrete State).
 * Implementa el comportamiento asociado al estado de "Vibración".
 */
public class Vibration implements MobileAlertState {

    /**
     * Implementación específica de la alerta para el estado de Vibración.
     * @param context La referencia al objeto Contexto.
     */
    @Override
    public void alert(MobileAlertStateContext context) {
        System.out.println("Está vibrando... brr... brr...");
    }
}
