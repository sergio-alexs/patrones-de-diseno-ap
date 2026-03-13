package com.patterns.behavioral.command;

/**
 * Representa la interfaz "Comando" (Command).
 * Declara un método (execute) para ejecutar una operación.
 * El "Invocador" (Invoker) usará esta interfaz para ejecutar la solicitud
 * sin conocer la implementación concreta del comando ni el receptor.
 */
public interface Command {

    /**
     * El método que será llamado por el Invocador para ejecutar la acción.
     */
    void execute();
}
