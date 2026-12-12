package supplychain;

import java.util.List;

public interface AbstractFactory {
    
    // Créer une entreprise (avec son CEO et la liste de ses usines)
    ICompany createCompany(String ceo, List<IFactory> factories);
    
    // Créer une usine (avec son pays)
    IFactory createFactory(String country);
    
    // Créer un entrepôt (avec son nom, son stock et ses employés)
    IWarehouse createWarehouse(String name, int stock, int employees);
    
}