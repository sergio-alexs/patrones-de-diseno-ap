package com.patterns.behavioral.interpreter;

/**
 * Representa la interfaz "Expresión Abstracta" (AbstractExpression).
 * Declara la operación de interpretación que es común a todas las expresiones
 * (terminales y no terminales) en el árbol de sintaxis.
 */
public interface Expression {

    /**
     * Interpreta un contexto dado.
     * @param context El contexto (una cadena) que contiene la información a interpretar.
     * @return El resultado de la interpretación (en este caso, un booleano).
     */
    boolean interpret(String context);
}
