package supplychain;

import java.util.ArrayList;
import java.util.List;

public class Company implements ICompany {
    
    private final String ceo;
    private final List<IFactory> factories;

    // Constructeur privé : c'est la fabrique qui va l'utiliser, pas le main directement
    Company(String ceo, List<IFactory> factories) {
        this.ceo = ceo;
        this.factories = factories;
    }

    @Override
    public int currentProductionCapacity() {
        int total = 0;
        // On parcourt chaque usine, puis chaque entrepôt pour additionner les stocks
        for (IFactory f : factories) {
            for (IWarehouse w : f.getWarehouses()) {
                total += w.getStock();
            }
        }
        return total;
    }

    @Override
    public String report() {
        StringBuilder sb = new StringBuilder();
        // 1. Le CEO sans espaces (ex: "Fatima Zahra" -> "FatimaZahra")
        sb.append(ceo.replace(" ", "")).append(":|");
        
        // 2. On parcourt les usines
        for (int i = 0; i < factories.size(); i++) {
            IFactory f = factories.get(i);
            if (i > 0) sb.append(", "); // Séparation entre usines
            
            sb.append(f.getCode()).append(":<"); // Ex: "M:<"
            
            // 3. On parcourt les entrepôts de l'usine
            List<IWarehouse> ws = f.getWarehouses();
            for (int j = 0; j < ws.size(); j++) {
                if (j > 0) sb.append(","); // Séparation entre entrepôts
                sb.append(ws.get(j).toString()); // Ex: "Me1:500-50"
            }
            sb.append(">");
        }
        sb.append("|");
        return sb.toString();
    }

    // ==========================================
    // LE BUILDER (Le lien avec l'Abstract Factory)
    // ==========================================
    public static Builder builder() {
        // Le Builder reçoit l'instance unique de la fabrique
        return new Builder(SupplyChainFactory.INSTANCE);
    }

    public static class Builder {
        private final AbstractFactory factory;
        private String ceo;
        private final List<IFactory> factories = new ArrayList<>();

        // Constructeur du Builder : il a besoin d'une fabrique pour travailler
        Builder(AbstractFactory factory) {
            this.factory = factory;
        }

        public Builder ceo(String name) {
            this.ceo = name;
            return this;
        }

        public Builder factory(String country, String... params) {
            // 1. On demande à la fabrique de créer une usine
            IFactory f = factory.createFactory(country);
            
            // 2. On lit les chiffres 2 par 2 (stock, employés)
            for (int i = 0; i + 1 < params.length; i += 2) {
                // On génère le nom (Code pays + "e" + numéro)
                String whName = f.getCode() + "e" + (f.getWarehouses().size() + 1);
                
                // On demande à la fabrique de créer l'entrepôt
                IFactory ignored = f; // Juste pour la lisibilité
                f.addWarehouse(factory.createWarehouse(
                        whName,
                        Integer.parseInt(params[i]),
                        Integer.parseInt(params[i + 1])
                ));
            }
            factories.add(f);
            return this;
        }

        public Company build() {
            // On demande à la fabrique de créer l'entreprise finale
            return (Company) factory.createCompany(ceo, factories);
        }
    }
}