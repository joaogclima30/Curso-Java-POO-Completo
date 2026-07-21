package interfaces.ExercicioFixacao;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import interfaces.ExercicioFixacao.entities.contract;
import interfaces.ExercicioFixacao.entities.installment;
import interfaces.ExercicioFixacao.services.ContractService;
import interfaces.ExercicioFixacao.services.PaypalServices;

public class program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            System.out.println("Entre com os dados do Contrato");
            System.out.println("Numero: ");
            int numero = sc.nextInt();
            System.out.println("Data (dd/MM/yyyy): ");
            LocalDate date = LocalDate.parse(sc.next(), fmt);
            System.out.println("Valor do contrato: ");
            double contrato = sc.nextDouble();

            contract contract = new contract(numero, date, contrato);

            System.out.println("Entre com o numero de parcelas: ");
            int parcelas = sc.nextInt();

            ContractService contractService = new ContractService(new PaypalServices());

            contractService.processContract(contract,parcelas);

            System.out.println("Parcelas: ");
            for (installment installment : contract.getInstallments()) {
			System.out.println(installment);
		}

            sc.close();
    }

}
