package POO.Heranca.classesMEtodosAbstratos;

public class Rectangle extends Shape {

    private Double width;
    private Double height;

    public Rectangle(String color, Double width, Double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public Double getwidth() {
        return width;
    }

    public void setwidth(Double width) {
        this.width = width;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    @Override
    public Double area(){
        return width * height;
    }

}
