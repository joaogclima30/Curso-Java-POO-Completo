package introducao_java;

import java.util.Scanner;

public class estrutura_condicional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         int minutos;
         double valor_pagar, diferenca_entre_minutos;

         System.out.println("Digite a quantidade de minutos: ");
            minutos = sc.nextInt();

         if (minutos<=50) {
             valor_pagar = 50.00;
             System.out.println("Valor a pagar: " + valor_pagar);
        }
         else if (minutos>50) {
             diferenca_entre_minutos = minutos - 100;
             valor_pagar = ((diferenca_entre_minutos*2) + 50);
              System.out.println("valor a pagar: " + String.format("%.2f", valor_pagar));
         }
       sc.close();
    }

}
