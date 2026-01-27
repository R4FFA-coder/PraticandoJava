package reis.rafa.poo.escola.dominio;

public class Estudante {
    public int idade;
    public String nome;
    public char sexo;
    public String turma;

    public void imprimeNome() {
        System.out.println(this.nome); //this diz que a variavel nome ele quer a da classe acima Estudante. coesao alta
    }
}