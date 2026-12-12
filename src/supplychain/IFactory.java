package supplychain;

import java.util.List;

public interface IFactory {
    
    // Une usine doit savoir donner son code pays (ex: "M" pour Maroc)
    String getCode();
    
    // Une usine doit pouvoir ajouter un entrepôt à sa liste
    void addWarehouse(IWarehouse w);
    
    // Une usine doit pouvoir donner la liste de tous ses entrepôts
    List<IWarehouse> getWarehouses();
    
}