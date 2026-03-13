package com.patterns.structural.facade;

/**
 * Representa la "Fachada" (Facade).
 * Proporciona una interfaz unificada y simplificada para un conjunto de
 * interfaces en un subsistema (las clases Gold, Silver y Black).
 * La fachada desacopla al cliente de la complejidad del subsistema.
 */
public class CreditMarket {

    private Credit gold;
    private Credit silver;
    private Credit black;

    /**
     * El constructor de la fachada se encarga de crear e inicializar
     * todos los objetos del subsistema complejo.
     */
    public CreditMarket(){
        gold = new Gold();
        silver = new Silver();
        black = new Black();
    }

    /**
     * Método simplificado para que el cliente vea el crédito Gold.
     * El cliente no necesita saber que existe una clase 'Gold'.
     */
    public void showCreditGold(){
        gold.showCredit();
    }

    /**
     * Método simplificado para que el cliente vea el crédito Silver.
     */
    public void showCreditSilver(){
        silver.showCredit();
    }

    /**
     * Método simplificado para que el cliente vea el crédito Black.
     */
    public void showCreditBlack(){
        black.showCredit();
    }
}
