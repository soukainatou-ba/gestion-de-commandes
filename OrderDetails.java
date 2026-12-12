
public class OrderDetails {
    private int id;
    private Product product; // Référence vers le produit
    private int quantite;
    private double prix; // Prix figé au moment de la commande

    public OrderDetails(int id, Product product, int quantite) {
        this.id = id;
        this.product = product;
        this.quantite = quantite;
        this.prix = product.getPrice(); 
    }

    public double getSubTotal() {
        return this.prix * this.quantite;
    }

    @Override
    public String toString() {
        return quantite + "x " + product.getName() + " (" + prix + " € unité) = " + getSubTotal() + " €";
    }
}