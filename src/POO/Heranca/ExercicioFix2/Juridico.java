package POO.Heranca.ExercicioFix2;

public class Juridico extends TaxPayer{

    private Integer numberEmployers;

    public Juridico() {
    }

    public Juridico(String name, Double anuallncome, Integer numberEmployers) {
        super(name, anuallncome);
        this.numberEmployers = numberEmployers;
    }

    public Integer getNumberEmployers() {
        return numberEmployers;
    }

    public void setNumberEmployers(Integer numberEmployers) {
        this.numberEmployers = numberEmployers;
    }

    public Double tax (){
        if (numberEmployers <= 10) {
            return getAnuallncome() * 0.16;
        } else if (numberEmployers > 10) {
            return getAnuallncome() * 0.14;
        }else {
            return 0.0;
        }
    }
}
