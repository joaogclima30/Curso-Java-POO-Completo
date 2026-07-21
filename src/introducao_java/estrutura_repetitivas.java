package introducao_java;

import java.util.Locale;
import java.util.Scanner;

public class estrutura_repetitivas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n, i ;

        n = sc.nextInt();

            for (i=1; i<=n; i++) {
                if (n % i==0) {
                    System.out.println(i);
                }
            }


        sc.close();
    }
}