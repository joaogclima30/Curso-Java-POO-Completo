package POO.Heranca.classesMEtodosAbstratos;

public class Circle extends Shape{

    private Double radius;

    public Circle (){
    }

    public Circle(String color, Double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public Double area(){
        return Math.PI * (radius * radius);
    }
}
