package reis.rafa.poo.empresa;

public class Funcionario {
    private String nome;
    private int idade;
    private double[] salarios;
    private String cargo;
    private double media;

    //Bloco de Inicializacao é executado independetemente, sempre o primeiro.
    {

    }

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public Funcionario() {
    }

    public void init(String nome, int idade, double salario, double salario2, double salario3) {
        this.nome = nome;
        this.idade = idade;
        this.salarios = new double[]{salario, salario2, salario3};

    }

    public void init(String nome, int idade, double salario, double salario2, double salario3, String cargo) {
        this.init(nome, idade, salario, salario2, salario3);
        this.cargo = cargo;
    }

    public void imprimeDado(){
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(cargo);
    }

    public void mediaSalarios(){
        for (double num: this.salarios) {
            media += num / 3;
        }
        System.out.println("Media Salarial: "+(int)media);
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

    public double[] getSalarios() {
        return salarios;
    }

    public void setSalarios(double[] salarios) {
        this.salarios = salarios;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}