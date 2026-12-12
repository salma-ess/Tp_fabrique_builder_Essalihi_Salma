package supplychain;

public interface ICompany {
    
    // L'entreprise doit savoir générer le rapport (ex: "FatimaZahra:|M:<...>|")
    String report();
    
    // L'entreprise doit savoir calculer sa capacité totale (la somme des stocks)
    int currentProductionCapacity();
    
}