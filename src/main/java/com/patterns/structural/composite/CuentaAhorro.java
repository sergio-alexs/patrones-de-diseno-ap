package com.patterns.structural.composite;

/**
 * Representa una "Hoja" (Leaf) en la estructura del Composite.
 * Es un objeto individual que no tiene hijos. Implementa las operaciones
 * definidas en la interfaz "Componente" (CuentaComponent).
 */
public class CuentaAhorro implements CuentaComponent {

    private Double amount;
    private String name;

    /**
     * Constructor para la cuenta de ahorro.
     * @param amount Saldo de la cuenta.
     * @param name   Nombre del titular de la cuenta.
     */
    public CuentaAhorro(Double amount, String name) {
        this.amount = amount;
        this.name = name;
    }

    @Override
    public void showAccountName() {
        System.out.println("Cuenta Ahorro: " + name);
    }

    @Override
    public Double getAmount() {
        return amount;
    }
}
