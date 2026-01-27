package reis.rafa.poo.escola.test;
import reis.rafa.poo.escola.dominio.Estudante;
import reis.rafa.poo.escola.dominio.ImpressoraEstudante;

public class estudanteP01 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();  //Cria a instancia da classe Estudante para criar o objeto
        Estudante estudante2 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

        estudante1.idade = 18;
        estudante1.nome = "Rafael Reis";
        estudante1.sexo = 'M';
        estudante1.turma = "3° Ano - Manhã";

        estudante2.idade = 20;
        estudante2.nome = "Valdisney";
        estudante2.sexo = 'M';
        estudante2.turma = "2° Ano - Manhã";

/*        impressora.imprime(estudante2);
        impressora.imprime(estudante1);

        impressora.imprime(estudante2);
        impressora.imprime(estudante1);
*/
    //    estudante2.imprime();


    }
}
