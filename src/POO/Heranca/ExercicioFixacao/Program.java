package POO.Heranca.ExercicioFixacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        System.out.println("Enter the number of products: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.printf("Product #%d data: \n", (i + 1));
            System.out.println("Common, used or imported (c/u/i) ?");
            char answ = sc.next().charAt(0);

            if (answ == 'c') {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Price: ");
                Double price = sc.nextDouble();

                list.add(new Product(price, name));
            }else if(answ == 'u'){
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Price: ");
                Double price = sc.nextDouble();
                System.out.println("Manufacture date (DD/MM/yyyy)");
                String data = sc.next();

                list.add(new UsedProduct(price, name, data));
            }else if (answ == 'i') {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Price: ");
                Double price = sc.nextDouble();
                System.out.println("Customs fee: ");
                Double customsFee = sc.nextDouble();

                list.add(new ImportedProduct(price, name, customsFee));
            }
        }

        System.out.println();
        System.out.println("ETIQUETAS DE PRECO:");
        for (Product prod : list) {
            System.out.println(prod.priceTag());
        }

        sc.close();

    }
}
