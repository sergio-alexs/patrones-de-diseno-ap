package com.patterns.behavioral.strategy;

/**
 * Representa el "Contexto" (Context).
 * Mantiene una referencia a un objeto de tipo "Estrategia" (Strategy) y
 * se comunica con él a través de la interfaz de la estrategia.
 * El contexto no conoce la implementación concreta de la estrategia.
 */
public class Context {

    private StragetyTextFormatter stragetyTextFormatter;

    /**
     * El constructor recibe la estrategia concreta que se usará.
     * Esto se conoce como inyección de dependencias.
     * @param stragetyTextFormatter La estrategia a utilizar.
     */
    public Context(StragetyTextFormatter stragetyTextFormatter){
        this.stragetyTextFormatter = stragetyTextFormatter;
    }

    /**
     * El método del contexto que ejecuta la acción.
     * En lugar de implementar la lógica por sí mismo, delega el trabajo
     * a la estrategia que le fue proporcionada.
     * @param text El texto a publicar/formatear.
     */
    public void publishText(String text){
        stragetyTextFormatter.format(text);
    }
}
