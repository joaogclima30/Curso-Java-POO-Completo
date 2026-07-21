package POO.Heranca.ExercicioFix2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<TaxPayer> list = new ArrayList<>();

        System.out.println("Enter the number of tax payers: ");
        int n = sc.nextInt();

        for(int i = 0; i < n ; i++) {
            System.out.printf("Tax payer #%d data: \n", (i+1));
            System.out.println("Individual or company (i/c)? ");
            char ch = sc.next().charAt(0);

            if (ch == 'i') {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Anual income: ");
                Double anuallncome = sc.nextDouble();
                System.out.println("Health expenditures: ");
                Double HealthExpenditures = sc.nextDouble();

                list.add(new Individual(name,anuallncome,HealthExpenditures));
            } else if (ch == 'c') {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Anual income: ");
                Double anuallncome = sc.nextDouble();
                System.out.println("Number of employes:  ");
                int employes = sc.nextInt();

                list.add(new Juridico(name, anuallncome, employes));
            }
        }

        System.out.println("TAXES PAID: ");

        for (TaxPayer taxpayer: list) {
            System.out.println(taxpayer.getName() + ": " + String.format("%.2f", taxpayer.tax()));
        }

        double sum = 0.0;

        for (TaxPayer taxpayer : list) {
            double tax = taxpayer.tax();
            System.out.println(taxpayer.getName() + ": " + String.format("%.2f", tax));
            sum += tax;
        }

        System.out.println("TOTAL TAXES: " + String.format("%.2f", sum));

        sc.close();
    }
}
