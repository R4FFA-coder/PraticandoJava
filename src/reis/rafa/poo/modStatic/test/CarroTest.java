package reis.rafa.poo.modStatic.test;

import reis.rafa.poo.modStatic.domain.Carro;

public class CarroTest {
    public static void main(String[] args) {
        Carro c1 = new Carro("BMW M3", 280, 140);
        Carro c2 = new Carro("CHEVROLET AGILE LTZ", 2001);
        Carro c3 = new Carro("F1000 TURBO DIESEL", 180, 90);

        Carro.setVelLimite(180); //velocidadeLimite setada em 180 = todos objetos instaciados herdara esse valor. tipo um metadado
        c1.imprime();
        c2.imprime();
        Carro.setVelLimite(100); //a partir daqui foi alterado para 100 e continuara assim. Polimorfismo
        c3.imprime();

        // Carro.setVelMax(500);  ERRO DE METODO NAO ESTATICO , N É POSSIVEL SETAR ATRIBUTO SE O METODO N FOR STATIC
        c1.imprime();
        System.out.println(Carro.getVelLimite());
        c2.imprime();


}}