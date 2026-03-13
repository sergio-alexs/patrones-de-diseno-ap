package com.patterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa el "Compuesto" (Composite).
 * Es un objeto que tiene una colección de hijos, que pueden ser tanto "Hojas"
 * (Leaf) como otros "Compuestos" (Composite).
 * Implementa las mismas operaciones que el Componente, pero las delega a sus hijos.
 */
public class CuentaComposite implements CuentaComponent {

    private List<CuentaComponent> childCuentas;

    public CuentaComposite(){
        this.childCuentas = new ArrayList<>();
    }

    /**
     * Muestra los nombres de cuenta de todos los componentes hijos.
     * La operación se delega a cada hijo en la composición.
     */
    @Override
    public void showAccountName() {
        for(CuentaComponent cuenta : childCuentas){
            cuenta.showAccountName();
        }
    }

    /**
     * Calcula y devuelve el saldo total sumando los saldos de todos
     * los componentes hijos.
     * @return El saldo total de todas las cuentas en la composición.
     */
    @Override
    public Double getAmount() {
        Double totalAmount = 0.0;
        for (CuentaComponent cuenta : childCuentas){
            totalAmount += cuenta.getAmount();
        }
        System.out.println("El saldo total del grupo de cuentas es: " + totalAmount);
        return totalAmount;
    }

    /**
     * Añade un componente (Hoja o Compuesto) a la lista de hijos.
     * @param cuenta El componente a añadir.
     */
    public void addCuenta(CuentaComponent cuenta){
        childCuentas.add(cuenta);
    }

    /**
     * Elimina un componente de la lista de hijos.
     * @param cuenta El componente a eliminar.
     */
    public void removeCuenta(CuentaComponent cuenta){
        childCuentas.remove(cuenta);
    }
}
