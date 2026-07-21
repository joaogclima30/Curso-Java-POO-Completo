package CollectionsGenerics.generics.application;

import java.util.Scanner;

import CollectionsGenerics.generics.entities.PrintService;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PrintService<Integer> ps = new PrintService<>();

        System.out.println("How many values? ");
        int n = sc.nextInt();
        
        System.out.println("Escreva os dados: ");
        for (int i = 0; i < n; i++) {
            Integer value = sc.nextInt();
            ps.addValue(value);
        }

        ps.print();
        System.out.println();
        System.out.println("First: " + ps.first());

        

        sc.close();
    }
}
