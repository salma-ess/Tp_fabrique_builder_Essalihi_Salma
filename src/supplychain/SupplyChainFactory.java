package supplychain;

import java.util.List;

public class SupplyChainFactory implements AbstractFactory {

    // C'est cette variable "INSTANCE" qui manquait à Company.java !
    // On crée une seule et unique fabrique pour tout le programme (pattern Singleton)
    public static final SupplyChainFactory INSTANCE = new SupplyChainFactory();

    // Constructeur privé : on empêche les autres classes de faire "new SupplyChainFactory()"
    private SupplyChainFactory() {
    }

    @Override
    public ICompany createCompany(String ceo, List<IFactory> factories) {
        // C'est ICI qu'on fait le vrai "new"
        return new Company(ceo, factories);
    }

    @Override
    public IFactory createFactory(String country) {
        // C'est ICI qu'on fait le vrai "new"
        return new Factory(country);
    }

    @Override
    public IWarehouse createWarehouse(String name, int stock, int employees) {
        // C'est ICI qu'on fait le vrai "new"
        return new Warehouse(name, stock, employees);
    }
}