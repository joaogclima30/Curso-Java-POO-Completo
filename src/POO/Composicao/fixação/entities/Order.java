package POO.Composicao.fixação.entities;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private Date date;
    private Client client;
    private String orderStatus;

    private List<OrderItem> itens = new ArrayList<>();

    public Order() {
    }

    public Order(Date date, Client client) {
        this.date = date;
        this.client = client;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void addItem (OrderItem item) {
        itens.add(item);
    }

    public void removeItem (OrderItem item) {
        itens.remove(item);
    }

    public double total() {
        double sum = 0.0;

        for (OrderItem item : itens) {
            sum += item.subTotal();
        }

        return sum;
    }

    public String toString () {
        StringBuilder sb = new StringBuilder();

        sb.append("ORDER SUMMARY: \n");
        sb.append("Client: " + client + "\n");
        sb.append("Order items: \n");
        for (OrderItem item : itens) {
            sb.append(item).append("\n");
        }

        sb.append("Total price: ");
        sb.append(total());

        return sb.toString();
    }


}
