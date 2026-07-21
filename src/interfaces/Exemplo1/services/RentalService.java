package interfaces.Exemplo1.services;

import java.time.Duration;

import interfaces.Exemplo1.model.CarRental;
import interfaces.Exemplo1.model.Invoice;

public class RentalService {

    private Double pricePerHour;
    private Double pricePerDay;
    private Taxservice taxservice; 
    
    public RentalService(Double pricePerHour, Double pricePerDay, Taxservice taxservice) {
        this.pricePerHour = pricePerHour;
        this.pricePerDay = pricePerDay;
        this.taxservice = taxservice;
    }
   
    public Double getPricePerHour() {
        return pricePerHour;
    }
   
    public void setPricePerHour(Double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }
   
    public Double getPricePerDay() {
        return pricePerDay;
    }
    
    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
    
    public void procesInvoice(CarRental carRental) {

        double minutes = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
        double hours = minutes/60.0;

        double basicPayment;
        if (hours <= 12.0) {
                basicPayment = pricePerHour * Math.ceil(hours);
        }else {
            basicPayment = pricePerDay * Math.ceil(hours/24);
        }

        double tax = taxservice.tax(basicPayment);

        carRental.setInvoice(new Invoice(basicPayment, tax));
    }


}
