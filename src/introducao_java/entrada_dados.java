package introducao_java;

import java.util.Scanner;

public class entrada_dados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x, y, z ;

        System.out.println("Digite 3 numeros para saber qual é o maior: ");
        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();

        if ((x>y) & (x>z)) {
            System.out.println("O maior valor é : " + x);
        } else if ((y>x) & (y>z)) {
            System.out.println("O maior valor é : " + y);
        } else if ((z>x) & (z>y) ) {
            System.out.println("O maior valor é : " + z);
        }

       sc.close();
    }
}
