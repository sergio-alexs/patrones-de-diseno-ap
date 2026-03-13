package co.relations.association.composition;

/**
 * Representa una "Parte" en una relación de Composición.
 * Una Habitación es una parte intrínseca de una Casa. Su existencia
 * depende directamente de la Casa; si la Casa se destruye, la Habitación
 * también deja de existir (su ciclo de vida está ligado al del "Todo").
 */
public class Habitacion {
    double tamano;

    /**
     * Constructor para la habitación.
     * @param t El tamaño de la habitación.
     */
    public Habitacion(double t) {
        this.tamano = t;
    }
}
