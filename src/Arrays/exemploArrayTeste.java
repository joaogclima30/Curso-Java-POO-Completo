package Arrays;

import java.util.Scanner;

public class exemploArrayTeste {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Digite quantos produtos cadastrar: ");
        int n = sc.nextInt();

        exemploArray [] produto = new exemploArray[n];


        for (int i = 0; i < produto.length; i++) {
            sc.nextLine();

            String nome = sc.next();
            double preco = sc.nextInt();

            produto [i] = new exemploArray(nome, preco);
        }

        double soma =0 ;
        double media = 0;

        for (int i = 0; i < produto.length; i++) {
            soma += produto[i].getPreco();
        }
        media = soma/ produto.length;

        System.out.println(media);
    }
}
