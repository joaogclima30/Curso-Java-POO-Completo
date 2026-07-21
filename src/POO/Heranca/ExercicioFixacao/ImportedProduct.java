package POO.Heranca.ExercicioFixacao;

public class ImportedProduct extends Product{

    //Taxa alfandegaria
    private Double customsFee;

    public ImportedProduct () {
    }

    public ImportedProduct(Double price, String name, Double customsFee) {
        super(price, name);
        this.customsFee = customsFee;
    }

    public Double getCustomsFee() {
        return customsFee;
    }

    public void setCustomsFee(Double customsFee) {
        this.customsFee = customsFee;
    }

    public Double totalPrice() {
        return getPrice() + customsFee;
    }

    @Override
    public String priceTag() {
        return getName() + " $ " + totalPrice() + " (Custom fee: $ " + customsFee + ")";
    }
}
