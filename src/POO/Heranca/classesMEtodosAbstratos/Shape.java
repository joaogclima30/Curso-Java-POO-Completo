package POO.Heranca.classesMEtodosAbstratos;

public abstract class Shape {

    private String color;

    public Shape() {
    }

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //MEtodos abstratos can not use a body
    public abstract Double area ();
}
