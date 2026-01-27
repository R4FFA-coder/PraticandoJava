package reis.rafa.poo.garagem;

public class carroTest {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        Carro carro02 = new Carro();

        carro01.init("F1000", "HB super Turbo", 1976);

        carro02.init("Agile", "LTZ", 2010, "10/2022");
        carro02.setAno(2012);

        carro01.imprime();
        carro02.imprime();
        System.out.println(carro01.getNome());

    }
}
