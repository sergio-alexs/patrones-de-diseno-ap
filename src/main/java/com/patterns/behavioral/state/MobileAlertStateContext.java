package com.patterns.behavioral.state;

/**
 * Representa el "Contexto" (Context).
 * Mantiene una instancia de un estado concreto que define el comportamiento actual.
 * El Contexto delega el comportamiento dependiente del estado al objeto de estado actual.
 */
public class MobileAlertStateContext {

    // Referencia al estado actual del objeto.
    private MobileAlertState currentState;

    /**
     * El constructor establece un estado inicial por defecto.
     */
    public MobileAlertStateContext(){
        // El estado inicial por defecto es 'Sonido'.
        currentState = new Sound();
    }

    /**
     * Permite cambiar el estado actual del contexto.
     * Este método puede ser llamado por los propios objetos de estado para
     * transicionar a un nuevo estado.
     * @param state El nuevo estado.
     */
    public void setState(MobileAlertState state){
        currentState = state;
    }

    /**
     * El método de acción del contexto.
     * En lugar de implementar el comportamiento directamente, delega la llamada
     * al objeto de estado actual.
     */
    public void alert(){
        currentState.alert(this);
    }
}
