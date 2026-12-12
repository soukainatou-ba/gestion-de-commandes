
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private LocalDate date;
    private Client client;
    // Relation 1 à * : une commande contient plusieurs lignes de détails
    private List<OrderDetails> details = new ArrayList<>();

    public Order(int id, LocalDate date, Client client) {
        this.id = id;
        this.date = date;
        this.client = client;
        client.addOrder(this);
    }

    public void addDetail(OrderDetails detail) {
        details.add(detail);
    }

    // Remplace l'attribut totalPrice surligné en le calculant
    public double getTotalPrice() {
        double total = 0;
        for (OrderDetails detail : details) {
            total += detail.getSubTotal();
        }
        return total;
    }

    public void afficherRecapitulatif() {
        System.out.println("=== Commande n°" + id + " du " + date + " ===");
        System.out.println("Client : " + client.getFullName());
        for (OrderDetails d : details) {
            System.out.println(" - " + d);
        }
        System.out.println("Total à payer : " + getTotalPrice() + " €\n");
    }
}