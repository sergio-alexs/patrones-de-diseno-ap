package co.relations.association.composition;

/**
 * Clase principal que demuestra el concepto de Composición (Composition).
 *
 * ## 5. Composición (Composition) - "Tiene un" (Relación Fuerte)
 * Es una relación "Todo-Parte" estricta. La parte no puede existir sin el todo.
 * El "todo" es responsable de crear y destruir a las partes. Si el objeto principal muere,
 * las partes mueren con él.
 *
 * **Concepto:** Una Casa tiene Habitaciones. Una "Habitación" no tiene sentido por sí sola
 * fuera de una casa. Si demueles la Casa, se destruyen las Habitaciones.
 *
 * **UML:** Una línea sólida con un diamante lleno (◆) en el lado del "Todo".
 *
 * ```mermaid
 * classDiagram
 *      class Casa {
 *          -Habitacion habitacionPrincipal
 *      }
 *      class Habitacion {
 *          -double metrosCuadrados
 *      }
 *      Casa *-- Habitacion : Tiene (fuerte)
 * ```
 */
public class Main {

    /**
     * Método principal para ejecutar el ejemplo de Composición.
     * Crea un objeto Casa, lo que implícitamente demuestra la creación
     * y el ciclo de vida de sus componentes (Habitaciones).
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Casa casa = new Casa();
    }
}
