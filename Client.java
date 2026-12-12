
import java.util.ArrayList;
import java.util.List;

public class Client {
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    // Relation 1 à * : un client peut passer plusieurs commandes
    private List<Order> orders = new ArrayList<>();

    public Client(int id, String firstname, String lastname, String email) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public String getFullName() {
        return firstname + " " + lastname;
    }
}