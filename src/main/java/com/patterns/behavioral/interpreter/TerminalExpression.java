package com.patterns.behavioral.interpreter;

/**
 * Representa una "Expresión Terminal" (TerminalExpression).
 * Implementa la interpretación para los símbolos terminales de la gramática.
 * Corresponde a los nodos "hoja" del árbol de sintaxis abstracta.
 */
public class TerminalExpression implements Expression {

    private String text;

    public TerminalExpression(String text){
        this.text = text;
    }

    /**
     * Implementación del método de interpretación para una expresión terminal.
     * En este caso, comprueba si el texto de esta expresión está contenido
     * en el contexto de entrada.
     * @param context El contexto a interpretar.
     * @return true si el contexto contiene el texto, false en caso contrario.
     */
    @Override
    public boolean interpret(String context) {
        return context.contains(text);
    }
}
