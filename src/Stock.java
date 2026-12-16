
public class Stock {
    private int quantite;

    public void entrer(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("quantité négative interdite");
        }
        quantite += n;
    }

    public void sortir(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("quantité négative interdite");
        }
        if (n > quantite) {
            throw new IllegalArgumentException("stock insuffisant");
        }
        quantite -= n;
    }

    public int quantite() {
        return quantite;
    }
}
