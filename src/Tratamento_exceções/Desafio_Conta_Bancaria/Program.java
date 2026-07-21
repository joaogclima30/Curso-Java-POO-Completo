package Tratamento_exceções.Desafio_Conta_Bancaria;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

           System.out.println("Enter account data");
           System.out.println("Number: ");
           int number = sc.nextInt();
           sc.nextLine();
           System.out.println("Holder: ");
           String holder = sc.nextLine();
           System.out.println("Initial balance: ");
           Double balance = sc.nextDouble();
           System.out.println("Withdraw limit: ");
           Double limit = sc.nextDouble();
           System.out.println();

           Account account = new Account(number, holder, balance, limit);


           System.out.println("Enter amount for withdraw: ");
           Double amount = sc.nextDouble();

           try {
               account.withDraw(amount);
               System.out.println("New balance: " + account.getBalance());
           }catch (BusinessException e ){
               System.out.println(e.getMessage());
           }



        sc.close();
    }
}
