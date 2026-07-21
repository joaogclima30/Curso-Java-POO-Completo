package desafioCadastroHotel;

import java.util.Scanner;

public class hotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        hotelEntetis [] quartos = new hotelEntetis[10];

        System.out.println("Quantos quartos seram rendados: ");
        int n = sc.nextInt();

        for (int i = 0; i < n ; i++) {
            System.out.println("Diaria # " + (i+1));
            System.out.println("Nome: ");
            String nome = sc.next();

            System.out.println("Email: ");
            String email = sc.next();

            System.out.println("Quarto: ");
            int quarto = sc.nextInt();

            quartos[i] = new hotelEntetis(nome, email, quarto);
        }

         //Emitir quartos ocupados
        System.out.println("Quartos ocupados: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d: %s, %s ", quartos[i].getQuarto(), quartos[i].getNome(), quartos[i].getEmail());
        }

        sc.close();
    }
}
