package introducao_java.entities;

public class Retangulo {
    public double altura;
    public double largura;

    public Retangulo(double altura, double largura) {
        this.altura = altura;
        this.largura = largura;
    }

    public double area (){
        return largura * altura ;
    }

    public double perimetro (){
        return (largura*2 + altura*2);
    }

    public double diagonal (){
        return Math.sqrt((largura*largura) + (altura*altura));
    }
}