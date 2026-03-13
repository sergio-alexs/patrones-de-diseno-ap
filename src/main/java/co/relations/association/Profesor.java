package co.relations.association;

/**
 * Representa una de las clases en una relación de Asociación.
 *
 * La Asociación es una relación estructural que especifica que objetos de un tipo
 * están conectados a objetos de otro. En este caso, un Profesor puede estar
 * asociado con un Estudiante. Es una relación de tipo "conoce a" o "usa un".
 * Ambos objetos tienen un ciclo de vida independiente.
 */
 // Clase pública Profesor
public class Profesor {

    // Atributo privado para el nombre del profesor
    private String nombre;

    /**
     * Asociación: Un profesor "conoce a" o está asociado con un estudiante.
     * El ciclo de vida de Estudiante no depende del de Profesor.
     */
    // Atributo privado que representa la asociación con un Estudiante
    private Estudiante estudiante;

    // Constructor público que inicializa el nombre
    public Profesor(String nombre) {
        this.nombre = nombre;
    }

    // Getter para el nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para el estudiante asociado
    public Estudiante getEstudiante() {
        return estudiante;
    }

    // Setter para asignar un estudiante
    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    /**
     * Un método que utiliza el objeto asociado.
     */
    // Método público que enseña al estudiante si está asignado
    public void ensenar() {
        // Verifica si hay un estudiante asignado
        if (estudiante != null) {
            // Imprime mensaje de enseñanza
            System.out.println(nombre + " está enseñando a " + estudiante.getNombre());
        } else {
            // Imprime mensaje si no hay estudiante
            System.out.println(nombre + " no tiene un estudiante asignado para enseñar.");
        }
    }

}
