package reis.rafa.poo.Associacao.test;

import reis.rafa.poo.Associacao.dominio.Escola;
import reis.rafa.poo.Associacao.dominio.Professor;

public class EscolaTest {
    public static void main(String[] args) {
        Professor professor = new Professor("Niki Longo");
        Professor[] professores = {professor};
        Escola escola = new Escola("CETI jose livio", professores);

        escola.imprime();



    }
}
