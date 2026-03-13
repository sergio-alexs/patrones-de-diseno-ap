package co.relations.association;

/**
 * Clase principal que demuestra el concepto de Asociación (Association).
 *
 * ## 2. Asociación (Association) - "Tiene" (Has-a)
 * Es una relación general entre dos clases.
 * Significa que las instancias de una clase conocen o interactúan con las instancias de otra,
 * pero no hay una relación fuerte de propiedad. Pueden existir independientemente.
 *
 * **Concepto:** Un Profesor conoce a un Estudiante (y viceversa, si fuera bidireccional).
 * Si el profesor se jubila, el estudiante sigue existiendo.
 *
 * **UML:** Una línea sólida simple entre las clases. A veces tiene una flecha
 * si es unidireccional (solo uno conoce al otro).
 *
 * Las Relaciones "Todo-Parte" (Has-a)
 * La Agregación y la Composición son tipos especiales de Asociación.
 * Ambas responden a la relación "Tiene un". La diferencia fundamental
 * radica en la fuerza de esa relación y el ciclo de vida de los objetos.
 *
 * ```mermaid
 * classDiagram
 *      class Profesor {
 *          -Estudiante estudiante
 *      }
 *      class Estudiante {
 *      }
 *      Profesor -- Estudiante : Conoce a
 * ```
 */
 // Clase pública Main para demostrar la asociación
public class Main {

    /**
     * Método principal para ejecutar el ejemplo de Asociación.
     * Crea objetos Estudiante y Profesor, los asocia y demuestra su interacción.
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    // Método principal estático
    public static void main(String[] args) {
         // Crea un nuevo Estudiante llamado Sergio
         Estudiante sergio= new Estudiante("Sergio");

         // Crea un nuevo Profesor llamado Profesor
         Profesor profesor = new Profesor("Profesor");
         // Asigna el estudiante al profesor
         profesor.setEstudiante(sergio);
         // El profesor enseña al estudiante
         profesor.ensenar();
    }
}
