package com.patterns.structural.composite;

/**
 * Representa el "Componente" (Component).
 * Declara la interfaz común para todos los objetos en la composición,
 * tanto para los objetos simples ("Hojas") como para los compuestos ("Composites").
 * Esto permite que los clientes traten a los objetos individuales y a las
 * composiciones de objetos de manera uniforme.
 */
public interface CuentaComponent {

    /**
     * Muestra el nombre de la cuenta. Un método común para hojas y compuestos.
     */
    void showAccountName();

    /**
     * Devuelve el saldo. En un compuesto, este valor típicamente será la suma
     * de los saldos de sus hijos.
     * @return El saldo de la cuenta.
     */
    Double getAmount();
}
