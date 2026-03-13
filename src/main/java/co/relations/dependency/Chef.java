package co.relations.dependency;

/**
 * Representa la clase que "depende" de otra para realizar una tarea.
 * Una Dependencia es la relación más débil entre clases. Indica que
 * una clase usa a otra de forma temporal, a menudo a través de parámetros
 * de método o variables locales.
 */
 // Clase pública Chef
public class Chef {

    /**
     * El chef cocina, lo cual depende de un {@code Cuchillo} para cortar.
     * **Dependencia:** El {@code Cuchillo} se pasa como parámetro al método,
     * lo que indica una relación de uso temporal. El Chef no "tiene" un Cuchillo
     * de forma permanente, solo lo "usa" para esta operación específica y luego lo "olvida".
     * @param miCuchillo El objeto Cuchillo que se usará para la operación.
     */
    // Método público que recibe un Cuchillo como parámetro y lo usa temporalmente
    public void cocinar(Cuchillo miCuchillo) {
        // Imprime mensaje de inicio de cocción
        System.out.println("El chef empieza a cocinar.");
        // Llama al método cortar del cuchillo
        miCuchillo.cortar();
    }
}
