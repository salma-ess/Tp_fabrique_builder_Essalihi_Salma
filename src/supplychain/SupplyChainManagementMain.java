package supplychain;

public class SupplyChainManagementMain {

    public static void main(String[] args) {
        // =============================
        // Test 1 : Affichage de la structure d'une entreprise
        // =============================
        System.out.println("=== Test 1: Affichage de la structure d'une entreprise ===");
        
        // Création d'une entreprise avec Builder
        // Chaque appel à factory() ajoute une usine avec ses entrepôts et employés
        Company company1 = Company.builder()
                .ceo("Fatima Zahra")
                // Usine au Maroc : paramètres = stock_entrepot1, employés_entrepot1, stock_entrepot2, ...
                .factory("Maroc", "500", "50", "300", "40", "200", "30")
                // Usine au Sénégal : deux entrepôts
                .factory("Senegal", "400", "35", "250", "25")
                .build();
                
        // Résultat attendu pour le rapport de l'entreprise
        String expectedReport1 = "FatimaZahra:|M:<Me1:500-50,Me2:300-40,Me3:200-30>, S:<Se1:400-35,Se2:250-25>|";
        String actualReport1 = company1.report();
        
        // Affichage des résultats
        System.out.println("Résultat attendu : " + expectedReport1);
        System.out.println("Résultat obtenu : " + actualReport1);
        System.out.println("Test réussi ? " + expectedReport1.equals(actualReport1));

        // =============================
        // Test 2 : Calcul de la capacité de production totale
        // =============================
        System.out.println("\n=== Test 2: Calcul de la capacité de production totale ===");
        
        // Création d'une autre entreprise avec Builder
        Company company2 = Company.builder()
                .ceo("Ahmed")
                .factory("Maroc", "500", "50", "300", "40", "200", "30")
                .factory("Senegal", "400", "35", "250", "25")
                .build();
                
        // Calcul de la capacité totale : somme des stocks de tous les entrepôts
        int expectedCapacity = 500 + 300 + 200 + 400 + 250; // = 1650
        int actualCapacity = company2.currentProductionCapacity();
        
        // Affichage des résultats
        System.out.println("Capacité attendue : " + expectedCapacity);
        System.out.println("Capacité obtenue : " + actualCapacity);
        System.out.println("Test réussi ? " + (expectedCapacity == actualCapacity));
    }
}