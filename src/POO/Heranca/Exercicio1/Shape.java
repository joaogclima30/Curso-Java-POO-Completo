package POO.Heranca.Exercicio1;

public class Shape {
    private double altura;
    private double largura;

    public Shape(double altura, double largura) {
        this.altura = altura;
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public String rotate (){
        return "Rodei";
    }

    public void playSound() {

    }
}
