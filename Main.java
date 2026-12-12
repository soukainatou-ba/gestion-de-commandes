
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // 1. Création des clients
        Client client1 = new Client(1, "Amadou", "Diallo", "amadou@email.com");
        Client client2 = new Client(2, "Fatou", "Ndiaye", "fatou@email.com");

        // 2. Création du catalogue de produits
        Product p1 = new Product(101, "Clavier mécanique", 75.0);
        Product p2 = new Product(102, "Souris sans fil", 30.0);
        Product p3 = new Product(103, "Écran 24 pouces", 180.0);

        // 3. Première commande (pour Amadou)
        Order commande1 = new Order(1001, LocalDate.now(), client1);
        commande1.addDetail(new OrderDetails(1, p1, 1)); // 1 clavier
        commande1.addDetail(new OrderDetails(2, p2, 2)); // 2 souris

        // 4. Deuxième commande (pour Fatou)
        Order commande2 = new Order(1002, LocalDate.now(), client2);
        commande2.addDetail(new OrderDetails(3, p3, 2)); // 2 écrans
        commande2.addDetail(new OrderDetails(4, p1, 1)); // 1 clavier

        // 5. Affichage des récapitulatifs dans la console
        commande1.afficherRecapitulatif();
        commande2.afficherRecapitulatif();
    }
}