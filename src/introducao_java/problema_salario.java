package introducao_java;

import java.util.Scanner;

public class problema_salario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantidade_horas, quantidade_idosos, sair, idade;
        double qtd_salarios, valor_hora, salario_bruto, fgts, inss,soma_salario_idosos, maior_salario,menor_salario_adultos, salario_liquido, media_salario_idosos, idade_pessoa_maior_salario;

        fgts = 0.11;
        inss = 0.10;
        quantidade_idosos = 0;
        soma_salario_idosos = 0;
        sair = 0;
        maior_salario = 0;
        menor_salario_adultos = Double.MAX_VALUE;
        qtd_salarios = 0;
        media_salario_idosos = 0;
        idade_pessoa_maior_salario = 0 ;

        while (sair != 999) {
            System.out.println("Qual a sua idade");
                idade = sc.nextInt();
            if (idade >= 18) {
                System.out.println("Qual a quantidade de horas trabalhadas: ");
                quantidade_horas = sc.nextInt();
                System.out.println("Qual o valor da hora");
                valor_hora = sc.nextDouble();


                salario_bruto = quantidade_horas * valor_hora;
                if (salario_bruto > 1800) {
                    salario_liquido = salario_bruto - ((fgts + inss) * salario_bruto);
                } else {
                    salario_liquido = salario_bruto;
                }

                if (idade >= 18 && idade <= 25) {
                    if (salario_liquido < menor_salario_adultos) {
                        menor_salario_adultos = salario_liquido;
                    }
                }

                if (idade>65) {
                    quantidade_idosos = quantidade_idosos + 1;
                    soma_salario_idosos = soma_salario_idosos + salario_liquido;
                    media_salario_idosos = soma_salario_idosos/quantidade_idosos;
                }

                if (salario_liquido> maior_salario) {
                    maior_salario = salario_liquido;
                    idade_pessoa_maior_salario = idade;
                }

                if (salario_liquido>=2500 && salario_liquido<=3000) {
                    qtd_salarios = qtd_salarios +1 ;
                }

                System.out.println("Se desejar continuar o processo digite (000), se nao, digite (999)");
                    sair = sc.nextInt();
            } //fecha o if maior
            else {
                System.out.println("Não é possivel calcular seu salário");
            }
        } //Fecha o while

        System.out.printf("Media salarial liquida dos idosos = %.2f%n ", media_salario_idosos);
        System.out.println("Idade da pessoa com o maior salário líquido: " + idade_pessoa_maior_salario );
        System.out.printf("o menor salário líquido dos funcionários entre 18 e 25 anos: %.2f %n", menor_salario_adultos );
        System.out.println(" a quantidade de salários líquidos entre 2500 e 3000: " + qtd_salarios);
        sc.close();
    }
}
