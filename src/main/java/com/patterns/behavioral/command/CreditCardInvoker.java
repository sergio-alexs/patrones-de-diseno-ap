package com.patterns.behavioral.command;

/**
 * Representa el "Invocador" (Invoker).
 * Este objeto desencadena la ejecución de un comando. No sabe nada sobre la
 * operación concreta que se está realizando ni sobre el receptor.
 * Solo conoce la interfaz "Comando" (Command).
 */
public class CreditCardInvoker {

    private Command command;

    public CreditCardInvoker(){}

    /**
     * Asigna un comando concreto al invocador.
     * El invocador puede ser configurado con diferentes comandos en tiempo de ejecución.
     * @param command El comando a ejecutar.
     */
    public void setCommand(Command command){
        this.command = command;
    }

    /**
     * Ejecuta el comando asignado.
     * Llama al método execute() del objeto Command.
     */
    public void run(){
        command.execute();
    }
}
