package reis.rafa.poo.Associacao.test;

import reis.rafa.poo.Associacao.dominio.Jogador;

public class JogadorTest {
    public static void main(String[] args) {
    Jogador jogador1 = new Jogador("Gabigol");
    Jogador jogador2 = new Jogador("CR7");
    Jogador jogador3 = new Jogador("Rafael");

    Jogador[] jogadores = {jogador1, jogador2, jogador3}; //array de objetos

        for (Jogador jogador : jogadores) { //foreach para array de objetos
            jogador.imprime();
        }



}}