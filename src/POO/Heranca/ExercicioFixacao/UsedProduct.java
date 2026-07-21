package POO.Heranca.ExercicioFixacao;

public class UsedProduct extends Product {

    private String data;

    public UsedProduct() {
    }

    public UsedProduct(Double price, String name, String data) {
        super(price, name);
        this.data = data;
    }

    @Override
    public String priceTag() {
        return getName() + " (used)  $ " + getPrice() + " (Manufacture date: " + data + ")";
    }
}
