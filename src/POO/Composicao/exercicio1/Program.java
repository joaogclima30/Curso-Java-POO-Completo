package POO.Composicao.exercicio1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner (System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


        System.out.println("Escreva o nome do departamento: ");
        String nameDepart = sc.nextLine();
        System.out.println("Dados do trabalhor: ");
        System.out.println("Nome: ");
        String nomeWorker = sc.nextLine();
        System.out.println("Level: (Junior, Pleno, Senior)");
        String Level = sc.nextLine();
        System.out.println("Salario Base: ");
        double salario = sc.nextDouble();
        Worker worker = new Worker(nomeWorker,salario, new Departament(nameDepart));

        System.out.println("Quantos contratos tem esse worker: ");
        int n = sc.nextInt();

        for (int i = 1; i < n ; i++) {
            System.out.printf("Enter contract #%d data %n", (i+1));
            System.out.print("Date (DD/MM/YYYY): ");
            Date contratoData = sdf.parse(sc.next());
            System.out.println("Valor por hora: ");
            double valuePerHour = sc.nextDouble();
            System.out.println("Duration (hours):");
            int hours = sc.nextInt();

            HourContract contract = new HourContract(contratoData, valuePerHour, hours);

        }
        sc.close();
    }
}
