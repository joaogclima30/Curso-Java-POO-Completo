package introducao_java;

import java.util.Scanner;

public class problema_sorvetes {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int soma_goiaba,resposta , soma_morango, soma_tapioca, i, sair;
        double porcentagem_morango, porcentagem_goiaba, porcentagem_tapioca ;

        soma_goiaba = 0;
        soma_morango = 0;
        soma_tapioca = 0;
        sair = 0;
        i = 0;
        while (sair != 999) {
            System.out.println("1 - Sabor Goiaba" + "    2 - Sabor Morango\n" + "    3 - Sabor Tapioca\n" + "    999 - Sair");
                resposta = sc.nextInt();

                if (resposta == 1 ) {
                    soma_goiaba = soma_goiaba + 1 ;
                }else if (resposta == 2 ) {
                    soma_morango = soma_morango + 1 ;
                }else if (resposta == 3 ) {
                    soma_tapioca = soma_tapioca + 1;
                }
           i = i + 1 ;

            System.out.println("Se desejar sair digite 999, se nao, digite 000 ");
                sair = sc.nextInt();

        }
        porcentagem_morango = soma_morango/i ;
        porcentagem_goiaba = soma_goiaba/i ;
        porcentagem_tapioca = soma_tapioca/i;

        System.out.println("O numero total de respostas foi: " +  i);
        System.out.println("Quant de goiaba: " + soma_goiaba + ", Quantidade de morango " + soma_morango + ", quantidade tapioca: " + soma_tapioca);
        System.out.println("Porcentagem de goiaba: " + porcentagem_goiaba + ", Porcentagem de morango " + porcentagem_morango + ", Porcentagem tapioca: " + porcentagem_tapioca);

        if (soma_goiaba >soma_morango && soma_goiaba> soma_tapioca ) {
            System.out.println("O sabor preferido é goiaba");
        }else if(soma_morango > soma_goiaba && soma_morango > soma_tapioca ) {
            System.out.println("O sabor preferido é morango");
        }else {
            System.out.println("O sabor preferido é tapioca");
        }


        sc.close();
    }
}
