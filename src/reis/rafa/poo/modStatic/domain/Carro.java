package reis.rafa.poo.modStatic.domain;

public class Carro {
    private String nome;
    private double velMax;
    private static double velLimite = 250; // classe static faz esse valor ser aplicado em todas as instacia, pois é aplicada na classe em si, ou seja todo objeto criado herdara esse valor sem mudanca.

    //bloco de inicializacao estatico por fazer referencia a classe, ele é executado apenas uma vez indepedente de quantos objetos criados.
    static {
        System.out.println("bloco de inicializacao estatico");
    }

    public Carro(String nome, double velMax) {
        this.nome = nome;
        this.velMax = velMax;
    }

    public Carro(String nome, double velMax, double velLimite) {
        this(nome, velMax);
        Carro.velLimite = velLimite;
    }

    public void imprime() {
        System.out.println("------------------");
        System.out.println("nome " + this.nome);
        System.out.println("velocidade Maxima " + this.velMax);
        System.out.println("velocidade Limite " + Carro.velLimite);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVelMax() {
        return velMax;
    }

    public void setVelMax(double velMax) {
        this.velMax = velMax;
    }

    public static double getVelLimite() { //metodos estaticos nao podem acessar atributos de objeto, pois, ha a chance de nenhum objeto ter sido criado/instanciado
        return velLimite;
    }

    public static void setVelLimite(double velLimite) { //metodos estaticos so podem acessar atributos estaticos.
        Carro.velLimite = velLimite;
    }
}