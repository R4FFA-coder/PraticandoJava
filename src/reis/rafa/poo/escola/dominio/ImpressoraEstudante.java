package reis.rafa.poo.escola.dominio;

public class ImpressoraEstudante {
    public void imprime(Estudante estudante){ //Classe com metodo tipo referencia.
        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);
        System.out.println(estudante.turma);
        System.out.println("");
        estudante.nome = "Xaruto uzucraki";  //mesma logica do laco de repeticao, vai dar alteracao no atributo nome quando for retornado.
    }
}
