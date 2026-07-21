package introducao_java;

import java.util.Scanner;

public class exercicio_tabela_verdade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean A, B , tabela;
        int escolha;

        System.out.println("Escolha um numero para a operação logica");
        System.out.println("1 para o operador E");
        System.out.println("2 para o operador ou");
        System.out.println("3 para o operador não");
        escolha = sc.nextInt();



        if (escolha == 1) {
            System.out.println("Tabela verdade do operador (E)");
            System.out.println("Escreva Verdadeiro ou Falso para a primeira coluna: ");
                A = sc.nextBoolean();
            System.out.println("Escreva Verdadeiro ou Falso para a segunda coluna: ");
                B = sc.nextBoolean();
            tabela = (A && B);
            System.out.println("Resultado = " + tabela);
        } else if (escolha == 2 ) {
            System.out.println("Tabela verdade do operador (OU)");
            System.out.println("Escreva Verdadeiro ou Falso para a primeira coluna: ");
            A = sc.nextBoolean();
            System.out.println("Escreva Verdadeiro ou Falso para a segunda coluna: ");
            B = sc.nextBoolean();
            tabela = (A || B);
            System.out.println("Resultado = " + tabela);
        } else if (escolha == 3) {
            System.out.println("Tabela verdade do operador (Não)");
            System.out.print("Escreva Verdadeiro ou Falso: ");
            A = sc.nextBoolean();
            System.out.println("Resultado = " + (!A));
        }
        sc.close();
    }
}