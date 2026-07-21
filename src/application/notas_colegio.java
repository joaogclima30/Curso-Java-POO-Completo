package application;

import introducao_java.entities.estudante;

import java.util.Scanner;

public class notas_colegio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o nome do aluno ");
        String nome = sc.next();
        System.out.println("Digite as 3 notas");
        double nota1 = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double nota3 = sc.nextDouble();

        estudante estudante = new estudante(nota1, nota2, nota3);

        System.out.printf("Nota final total: %.2f %n ", estudante.notafinal());
        System.out.println(estudante);

        sc.close();
    }
}
