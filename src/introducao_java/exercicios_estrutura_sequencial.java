package introducao_java;

import java.util.Scanner;

public class exercicios_estrutura_sequencial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         int hora;

         System.out.println("Digite que horas são: ");
             hora = sc.nextInt();

         if (hora<=12) {
             System.out.println("Bom dia magnata!!!!");
         }
         else if ((hora>12) && (hora<18)){
             System.out.println("Boa tarde magnata");
         }
         else if ((hora>=18) && (hora<=24)){
             System.out.println("Boa noite magnata");
        }
     sc.close();
    }
}
