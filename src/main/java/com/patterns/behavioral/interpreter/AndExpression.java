package com.patterns.behavioral.interpreter;

/**
 * Representa una "Expresión No Terminal" (Non-terminal Expression).
 * Define una operación (en este caso, un 'Y' lógico) sobre otras expresiones.
 * Contiene otras expresiones (terminales o no terminales) y delega
 * la interpretación en ellas.
 */
public class AndExpression implements Expression {

    private Expression expression1;
    private Expression expression2;

    public AndExpression(Expression expression1, Expression expression2){
        this.expression1 = expression1;
        this.expression2 = expression2;
    }

    /**
     * Interpreta el contexto evaluando sus dos expresiones hijas y combinando
     * sus resultados con una operación AND.
     * @param context El contexto a interpretar.
     * @return true si ambas expresiones hijas son verdaderas, false en caso contrario.
     */
    @Override
    public boolean interpret(String context) {
        return expression1.interpret(context) && expression2.interpret(context);
    }
}

