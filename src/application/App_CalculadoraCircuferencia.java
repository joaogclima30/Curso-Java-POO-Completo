package application;

import introducao_java.entities.Calculadora_Circuferencia;

import java.util.Scanner;

public class App_CalculadoraCircuferencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva o raio da circuferencia");
        double raio = sc.nextDouble();

        Calculadora_Circuferencia circuferencia = new Calculadora_Circuferencia(raio);

        System.out.format("Valor da circuferencia = %.2f %n ", Calculadora_Circuferencia.circuferencia());
        System.out.format("Valor do volume da esfera = %.2f %n", Calculadora_Circuferencia.volume());
        System.out.println("Valor de pi = 3,14 ");
        sc.close();
    }
}
