package POO.Enumeracao;

public class Jogador {
    public Integer x;
    public Integer y;

    boolean andar(posicao posicao) {
        switch (posicao){
            case NORTE -> y++;
            case SUL -> y--;
            case LESTE -> x++;
            case OESTE -> x--;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Jogador{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
