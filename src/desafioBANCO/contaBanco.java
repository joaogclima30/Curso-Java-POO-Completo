package desafioBANCO;

import java.util.Scanner;

public class contaBanco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



         System.out.println("Digite o numero da conta: ");
        int numeroConta = sc.nextInt();
       System.out.println("Escreva o nome do dono da conta: ");
        String usuario = sc.next();
        System.out.println("Tem deposito inicial ? (s/n)");
        char chaveDep = sc.next().charAt(0);
        banco cliente;
       
       
        if (chaveDep == 's') {
            System.out.println("Qual a quantidade do deposito inicial: ");
            double depositoInicial = sc.nextDouble();
            cliente = new banco(numeroConta, usuario, depositoInicial);
        } else {
            cliente = new banco(numeroConta, usuario);
        }

        System.out.println("Dados da conta: ");
        System.out.println(cliente.emitirDadosConta());

        //Depositvar valor conta
        System.out.println("Deposite um valor na conta: ");
        double valordeposito = sc.nextDouble();
        cliente.deposito = valordeposito;
        System.out.println(cliente.emitirDeposito());

        //Sacar valor conta
        System.out.println("Digite um valor para sacar de sua conta: ");
        double saque = sc.nextDouble();
        cliente.saque = saque;

        if (saque > cliente.saldo) {
            System.out.println("N é possivel fazer o saque,(Valor maior que o saldo da conta)");
        }else {
            System.out.println(cliente.emitirSaque());
        }


        sc.close();
    }
}
