package supplychain;

import java.util.ArrayList;
import java.util.List;

public class Factory implements IFactory {
    
    private final String country;
    private final List<IWarehouse> warehouses;

    public Factory(String country) {
        this.country = country;
        this.warehouses = new ArrayList<>();
    }

    @Override
    public String getCode() {
        // Prend la première lettre du pays et la met en majuscule (ex: "Maroc" -> "M")
        return country.substring(0, 1).toUpperCase();
    }

    @Override
    public void addWarehouse(IWarehouse w) {
        warehouses.add(w);
    }

    @Override
    public List<IWarehouse> getWarehouses() {
        return warehouses;
    }
}