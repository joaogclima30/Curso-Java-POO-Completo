package introducao_java.entities;

public class Calculadora_Circuferencia {
    public static double raio;
    public static double pi ;

    public Calculadora_Circuferencia(double raio) {
        this.raio = raio;
    }

    public static double circuferencia(){
    pi = 3.14;
        return (2 * pi * raio);
    }

    public static double volume(){
        return 4/3 * (pi * raio*raio*raio);
    }

}
