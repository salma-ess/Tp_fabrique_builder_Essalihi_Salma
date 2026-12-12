package supplychain;

public class Warehouse implements IWarehouse {
    
    private final String name;
    private final int stock;
    private final int employees;

    // Le constructeur : c'est la fabrique qui va l'utiliser pour créer l'entrepôt
    public Warehouse(String name, int stock, int employees) {
        this.name = name;
        this.stock = stock;
        this.employees = employees;
    }

    // On respecte le contrat IWarehouse
    @Override
    public int getStock() {
        return stock;
    }

    // C'est cette méthode qui va formater le texte pour le rapport !
    @Override
    public String toString() {
        return name + ":" + stock + "-" + employees;
    }
}