
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Panier {
    private BigDecimal total = BigDecimal.ZERO;

    public void ajouter(BigDecimal prixHt) {
        total = total.add(prixHt);
    }

    public BigDecimal totalTtc() {
        return total.multiply(new BigDecimal("1.20"))
                    .setScale(2, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        Panier panier = new Panier();
        panier.ajouter(new BigDecimal("10.00"));
        panier.ajouter(new BigDecimal("5.50"));
        System.out.println(panier.totalTtc());
    }
}
