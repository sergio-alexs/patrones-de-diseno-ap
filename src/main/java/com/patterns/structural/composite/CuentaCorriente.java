package com.patterns.structural.composite;

/**
 * Representa otra "Hoja" (Leaf) en la estructura del Composite.
 * Al igual que CuentaAhorro, es un objeto individual que no tiene hijos y que
 * implementa las operaciones de la interfaz "Componente" (CuentaComponent).
 */
public class CuentaCorriente implements CuentaComponent {

    private Double amount;
    private String name;

    /**
     * Constructor para la cuenta corriente.
     * @param amount Saldo de la cuenta.
     * @param name   Nombre del titular de la cuenta.
     */
    public CuentaCorriente(Double amount, String name) {
        this.amount = amount;
        this.name = name;
    }

    @Override
    public void showAccountName() {
        System.out.println("Cuenta Corriente: " + name);
    }

    @Override
    public Double getAmount() {
        return amount;
    }
}
