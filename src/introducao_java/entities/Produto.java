package introducao_java.entities;

public class Produto {
    private String name;
    private double price;
    private int quantity;

    public Produto(String name, double price, int quantity) {
        this.price = price;
        this.quantity = quantity;
        this.name = name;
    }

    //Getters Setters Name
    public String getName (){
        return name ;
    }

    public void setName (String name ) {
        this.name = name;
    }

    //Getters Setters Price

    public double getPrice (){
        return price;
    }

    public void setPrice (double price ){
        this.price = price;
    }

    //Getters Setters Quantity

    public int getQuantity (){
        return quantity;
    }

    public void setQuantity (int quantity){
        this.quantity = quantity;
    }


    public double TotalValueInStock(){
        return price * quantity;
    }

    public void AddProducts (int quantity){
        this.quantity += quantity;
    }

    public void RemoveProducts(int quantity){
        this.quantity -=quantity;
    }

    public String toString (){
        return "Product data: " +
                name + ", $ " +
                price  + ", " +
                quantity + " units, Total: $ " +
                TotalValueInStock();
    }

}
