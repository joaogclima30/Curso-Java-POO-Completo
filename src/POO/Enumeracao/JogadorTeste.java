package POO.Enumeracao;

public class JogadorTeste {
    public static void main(String[] args) {

        Jogador jogador = new Jogador();

        jogador.x = 2;
        jogador.y= 2;

        jogador.andar(posicao.NORTE);
        jogador.andar(posicao.LESTE);
        jogador.andar(posicao.NORTE);
        jogador.andar(posicao.OESTE);


        System.out.println("Posição do jogador: " + jogador.toString());

    }
}
