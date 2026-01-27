package reis.rafa.poo.garagem;

public class Carro {
    private String nome;
    private String modelo;
    private int ano;
    private String lastRevisao;

    public void imprime() {

        System.out.println("Carro: " + this.nome + " Modelo: " + this.modelo + " Ano Fab: " + this.ano + " Data Ultima Revisão: " + this.lastRevisao);
    }

    public void init(String nome, String modelo, int ano) {
        this.nome = nome;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void init(String nome, String modelo, int ano, String lastRevisao) {
        this.init(nome, modelo, ano);
        this.lastRevisao = lastRevisao;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
}