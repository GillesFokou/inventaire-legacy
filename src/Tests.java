
import java.math.BigDecimal;

public class Tests {

    public static void main(String[] args) {
        testerPanier();
        testerStock();
        System.out.println("Tous les tests sont réussis !");
    }

    private static void testerPanier() {
        Panier panier = new Panier();
        panier.ajouter(new BigDecimal("10.00"));
        panier.ajouter(new BigDecimal("5.50"));

        BigDecimal resultatAttendu = new BigDecimal("18.60");

        if (panier.totalTtc().compareTo(resultatAttendu) != 0) {
            throw new AssertionError("Erreur dans le calcul du panier");
        }

        System.out.println("Test Panier réussi");
    }

    private static void testerStock() {
        Stock stock = new Stock();

        stock.entrer(10);

        if (stock.quantite() != 10) {
            throw new AssertionError("Erreur lors de l'entrée en stock");
        }

        verifierRefus(() -> stock.entrer(-1));
        verifierRefus(() -> stock.sortir(-1));
        verifierRefus(() -> stock.sortir(11));

        stock.sortir(3);

        if (stock.quantite() != 7) {
            throw new AssertionError("Erreur lors de la sortie du stock");
        }

        System.out.println("Tests Stock réussis");
    }

    private static void verifierRefus(Runnable operation) {
        try {
            operation.run();
            throw new AssertionError("Une opération invalide a été acceptée");
        } catch (IllegalArgumentException attendu) {
            // Le refus de l'opération est attendu.
        }
    }
}
