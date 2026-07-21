package introducao_java;

import java.util.Scanner;

public class problema_emprestimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean aprovado;
        String nome, ocupacao, restricao_credito;
        int idade,numero_parcelas, score, tempo_empregraticio;
        double salario, ano_parcela, valor_solicitado, limite_parcela, limite_idade;

        System.out.println("Digite seu nome");
            nome = sc.next();
        System.out.println("Digite sua idade :");
            idade = sc.nextInt();
        System.out.println("Qual o valor solicitado: ");
            valor_solicitado = sc.nextDouble();
        System.out.println("Qual o numero de parcelas? ");
            numero_parcelas = sc.nextInt();
        System.out.println("Qual seu salário ? ");
            salario = sc.nextDouble();
        System.out.println("Qual sua ocupação (comum ou funcionário público) ");
            ocupacao = sc.next();
        System.out.println("Possui restrição de credito (sim/nao)");
            restricao_credito = sc.next();
        System.out.println("Qual seu score de crédito? (de 0 a 1000)");
            score = sc.nextInt();
        System.out.println("Tempo de vínculo empregatício atual: ");
            tempo_empregraticio = sc.nextInt();

        limite_parcela = salario * 0.35;
        limite_idade = ((numero_parcelas/12) + idade); //para descobrir o prazo em anos

        aprovado = (true);

        if ((idade<18) || (idade>75)) {
            aprovado = (false);
        }

        if (limite_parcela>valor_solicitado) {
            aprovado = (false);
        }

        if (score>700) {
            limite_parcela = salario * 0.55;
        }

        if (limite_idade >= 80) {
            aprovado = (false);
        }

        if (score<100) {
            aprovado = (false);
        }

        if ((score>100) && (score<500)) {
            if (ocupacao.equalsIgnoreCase("funcionário") || ocupacao.equalsIgnoreCase("funcionário público")){
                aprovado = (true);
            } else {
                aprovado = (false);
            }
        }

        if ((valor_solicitado<1000) && (valor_solicitado>100.000)) {
            aprovado = (false);
        }

        if ((numero_parcelas<10) && (numero_parcelas>72)) {
            aprovado = (false);
        }

        System.out.println("Resultado do emprestimo: " + aprovado);

        sc.close();
    }

}
