package POO.Heranca.Exercicio2;

public class Program {
    public static void main(String[] args) {

        BusinessAccount account = new BusinessAccount(1923, "Joao", 0.0, 320);

        //Upcasting Transformar subclasse em SuperClasse de cara (pois dividem as mesmas caracteristicas)
        Account acc1 = new SavingsAccount();
        //Upcasting
        Account acc3 = new BusinessAccount();

        //DownCasting
        BusinessAccount acc2 = (BusinessAccount) acc3;

        /* Obs é mais usado Upcasting doq downcasting*/

        //N funciona pois a classe account é abstrata
        //Account conta1 = new Account(1230,"Joao", 1000);

        Account poupanca= new SavingsAccount(1230,"Joao", 1000,0);

        poupanca.withDraw(500);

        //conta1.withDraw(500);

        System.out.println(account.getSaldo());
        //System.out.println(conta1.getSaldo());
        System.out.println(poupanca.getSaldo());

    }
}
