package co.relations.association.composition;

/**
 * Representa la clase "Todo" en una relación de Composición.
 * La Composición es una forma fuerte de Agregación donde las "partes"
 * (como las Habitaciones) no pueden existir independientemente del "todo"
 * (la Casa). El ciclo de vida de la parte está ligado al del todo.
 */
public class Casa {

    private Habitacion habitacionPrincipal;

    /**
     * Constructor de la Casa.
     * **COMPOSICIÓN:** La Casa es responsable de crear sus propias Habitaciones.
     * Esto significa que el ciclo de vida de la 'habitacionPrincipal'
     * está intrínsecamente ligado al de la 'Casa':
     * la habitación "nace" cuando se crea la casa y "muere" cuando la casa se destruye.
     */
    public Casa() {
        this.habitacionPrincipal = new Habitacion(20.5);
    }
}
