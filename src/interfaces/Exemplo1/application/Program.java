package interfaces.Exemplo1.application;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import interfaces.Exemplo1.model.CarRental;
import interfaces.Exemplo1.model.Vehicle;
import interfaces.Exemplo1.services.BrazilTaxService;
import interfaces.Exemplo1.services.RentalService;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

       DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Entre com os dados do aluguel");     
        System.out.println("Modelo do carro: ");
        String carModel = sc.nextLine();
        System.out.println("Retirada dd/MM/yyyy HH:mm");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
        System.out.println("Retirada dd/MM/yyyy HH:mm");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);

        //Quando no construtor é Objeto sendo o tipo Vehicle vehicle, bastar fazer new Vehicle(carModel)
        CarRental cr = new CarRental(start, finish,new Vehicle(carModel));

        System.out.println("Entre com o preço por hora: ");
        Double pricePerHour = sc.nextDouble();
        System.out.println("Entre com o preço por dia: ");
        Double pricePerDay = sc.nextDouble();

        RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());

        rentalService.procesInvoice(cr);

        System.out.println("FATURA: ");
        System.out.println("Pagamento Básico: " + cr.getInvoice().getBasicPayment());
        System.out.println("Imposto: " + cr.getInvoice().getTax());
        System.out.println("Pagamento total: "+ cr.getInvoice().getTotalPayment());


        sc.close();
    }
}
