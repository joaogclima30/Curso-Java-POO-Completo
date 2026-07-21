package Tratamento_exceções;

import java.util.Scanner;

public class Exemplo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String[] vect = sc.nextLine().split(" ");
            int position = sc.nextInt();
            System.out.println(vect[position]);
        }
        catch (ArrayIndexOutOfBoundsException e ){
            System.out.println("Invalid position!!!!");
        }
        //contém código a ser executado independentemente de ter ocorrido ou não uma exceção.
        finally {
            System.out.println("End of program");
        }

        sc.close();
    }
}
