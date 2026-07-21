package POO.Heranca.ExercicioFix2;

public class Individual extends TaxPayer{

    private Double HealthExpenditures;

    public Individual(String name, Double anuallncome, Double HealthExpenditures) {
        super(name, anuallncome);
        this.HealthExpenditures = HealthExpenditures;
    }

    public Double getHealthExpenditures() {
        return HealthExpenditures;
    }

    public void setHealthExpenditures(Double healthExpenditures) {
        HealthExpenditures = healthExpenditures;
    }

    public Double tax() {
        if (getAnuallncome() < 20000){
            return (getAnuallncome() * 0.15) - (HealthExpenditures * 0.50);
        } else if (getAnuallncome() >= 20000) {
            return (getAnuallncome() * 0.25) - (HealthExpenditures * 0.50);
        }else{
            return 0.0;
        }

    }
}
