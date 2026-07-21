package application;

import introducao_java.entities.Retangulo;

import java.util.Scanner;

public class App_Retangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter retangle width and height");
        double largura = sc.nextDouble();
        double altura = sc.nextDouble();

        Retangulo retangulo = new Retangulo(largura, altura);

        System.out.format("Area do retangulo= %.2f /n ", retangulo.area());
        System.out.format("Perimetro do retangulo= %.2f /n  ", retangulo.perimetro());
        System.out.format("Diagonal do retangulo= %.2f /n  ", retangulo.diagonal());


        sc.close();
    }
}