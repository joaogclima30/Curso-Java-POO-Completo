package Arrays;

import java.util.Scanner;

public class exemploMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Defina o numero de linhas");
        int l = sc.nextInt();

        System.out.println("Defina o numero de colunas");
        int c = sc.nextInt();

        int [][] matriz = new int[l][c];

        for (int i = 0; i < l; i++) {
            for (int j = 0 ; j < c ; j++) {
                System.out.printf("Escreva o elemento %d %d %n", i+1, j+1 );
                matriz [i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < l; i++) {
            for (int j = 0 ; j < c ; j++) {
                System.out.print(matriz [i][j] + "");
            }
        }

        sc.close();
    }
}
