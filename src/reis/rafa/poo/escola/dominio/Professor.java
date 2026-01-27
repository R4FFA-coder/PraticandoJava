package reis.rafa.poo.escola.dominio;

public class Professor {
    private String nome;
    private int idade;
    private double matricula;
    private char sexo;

    public void imprime(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.matricula);
        System.out.println(this.sexo);
    }

    public void init(String nome, int idade, double matricula, char sexo){
        this.nome = nome;
        this.idade = idade;
        this.matricula  = matricula;
        this.sexo= sexo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getMatricula() {
        return matricula;
    }

    public void setMatricula(double matricula) {
        this.matricula = matricula;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
}