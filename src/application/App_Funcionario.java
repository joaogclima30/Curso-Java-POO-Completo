package application;

import introducao_java.entities.Funcionario;

import java.util.Scanner;

public class App_Funcionario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nome: ");
            String nome = sc.nextLine();
        System.out.println("Salario bruto: ");
            double salario_bruto = sc.nextDouble();
        System.out.println("Taxa: ");
            double taxa = sc.nextDouble();
        System.out.format("Qual a porcentagem de aumento? ");
            double porcentagem = sc.nextDouble();

            Funcionario funcionario = new Funcionario(nome, salario_bruto, taxa, porcentagem);

        System.out.format("Salário liquido sem aumento: %s, $ %.2f %n", nome, funcionario.salarioLiquido ());
        System.out.format("Salario atualizado com aumento: %s , $ %.2f %n ", nome, funcionario.aumentoSalario ());


        sc.close();
    }
}
