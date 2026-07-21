package POO.Composicao.fixação;

import POO.Composicao.fixação.entities.*;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter cliente data:");
        System.out.println("Name: ");
        String name = sc.nextLine();
        System.out.println("Email: ");
        String email = sc.nextLine();

        Client cliente = new Client (name, email);

        System.out.println("Enter order data:");
        System.out.println("Status: ");
        Status statusOrder = Status.valueOf(sc.next());


        System.out.println("How many items to this order? ");
        int n = sc.nextInt();
        sc.nextLine();

        Order order = new Order();
        order.setClient(cliente);

        for (int i = 0 ; i < n ; i++) {
            System.out.printf("Enter #%d item data: \n", (i+1));
            System.out.println("Name: ");
            String nameProduct = sc.nextLine();
            System.out.println("Price: ");
            double price = sc.nextDouble();
            System.out.println("Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            Product produto = new Product (price, nameProduct);
            OrderItem item = new OrderItem(quantity, price, produto);
            order.addItem(item);
        }


        System.out.println(order);

        sc.close();
    }
}
