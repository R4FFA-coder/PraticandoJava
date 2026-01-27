package reis.rafa.poo.Associacao.test;

import reis.rafa.poo.Associacao.dominio.Jogador;
import reis.rafa.poo.Associacao.dominio.Time;

public class JogadorTest2 {
    public static void main(String[] args) {
        Jogador jogador = new Jogador("Mateus Vital");
        Time time = new Time("Corinthians");

        jogador.setTime(time);
        jogador.imprime();


    }
}