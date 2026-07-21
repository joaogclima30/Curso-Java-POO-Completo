package POO.Heranca.classesMEtodosAbstratos;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        List<Shape> list = new ArrayList<>();

        System.out.println("Digite quantas formas vc vai digitar: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Retangulo ou Circulo (r/c) ?");
            char ch = sc.next().charAt(0);

            if (ch == 'r') {
                System.out.println("Color: ");
                String color = sc.next();
                System.out.println("Width: ");
                Double width = sc.nextDouble();
                System.out.println("Height");
                Double height = sc.nextDouble();

                list.add(new Rectangle(color, width,height));
            } else if (ch == 'c') {
                System.out.println("Color: ");
                String color = sc.next();
                System.out.println("Radius: ");
                Double radius = sc.nextDouble();

                list.add(new Circle(color, radius));
            }
        }

        System.out.println("SHAPE AREAS: ");
        for (Shape shape : list) {
            System.out.println(shape.area());
        }

        sc.close();
    }
}
