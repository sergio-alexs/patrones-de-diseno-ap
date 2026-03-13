package com.patterns.behavioral.interpreter;

/**
 * Representa otra "Expresión No Terminal" (Non-terminal Expression).
 * Define una operación 'O' lógico sobre otras expresiones.
 */
public class OrExpression implements Expression {

    private Expression expression1;
    private Expression expression2;

    public OrExpression(Expression expression1, Expression expression2){
        this.expression1 = expression1;
        this.expression2 = expression2;
    }

    /**
     * Interpreta el contexto evaluando sus dos expresiones hijas y combinando
     * sus resultados con una operación OR.
     * @param context El contexto a interpretar.
     * @return true si al menos una de las expresiones hijas es verdadera.
     */
    @Override
    public boolean interpret(String context) {
        return expression1.interpret(context) || expression2.interpret(context);
    }
}
