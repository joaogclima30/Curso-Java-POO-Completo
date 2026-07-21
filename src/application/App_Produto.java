package application;

import introducao_java.entities.Produto;

import java.util.Scanner;

public class App_Produto {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter product data: ");
        System.out.println("Name of the product");
            String name = sc.nextLine();
        System.out.println("Price of the product");
            double price = sc.nextDouble();
        System.out.println("Quantity in stock: ");
            int quantity = sc.nextInt();

        Produto produto = new Produto(name, price, quantity);

        produto.setName("Computador");

        System.out.println("Update name : " + produto.getName());

        produto.setPrice (500);

        System.out.println("Update price: " + produto.getPrice());

        produto.setQuantity (2);

        System.out.println("Update quantity " + produto.getQuantity());


        System.out.println(produto);
        sc.close();
    }
}
