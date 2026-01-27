package reis.rafa.aulasjava;
import  java.util.Scanner;
public class principal {
    public static void main(String[] args) {
        //imprima o dia da semana considerando 1 como Domingo
        //dado os valores, imprima se o dia é util ou final de semana
        Scanner teclado = new Scanner(System.in);




        System.out.println("Digite um numero de 1 a 7 correspondente ao dia da semana");
        int dia = teclado.nextByte();

        switch (dia) {
            case 1:
                System.out.println("Domingo!");
                System.out.println("FDS");
                break;
            case 2:
                System.out.println("Segunda-feira!");
                System.out.println("Dia util");
                break;
            case 3:
                System.out.println("Terça-feira");
                System.out.println("Dia util");
                break;
            case 4:
                System.out.println("Quarta-feira");
                System.out.println("Dia util");
                break;
            case 5:
                System.out.println("Quinta-feira");
                System.out.println("Dia util");
                break;
            case 6:
                System.out.println("Sexta-feira");
                System.out.println("Dia util");
                break;
            case 7:
                System.out.println("Sabado!");
                System.out.println("FDS");
                break;
            default:
                System.out.println("Opcao Invalida!");
                break;


        }
    }
}
/* outro exemplo do uso switch
*
* switch(dia){
* case 1: se nao fechar com break, da para imprimir o final de semana escolhendo qualquer das duas opcoes 1 e 7
* case 7:
*   System.out.println("FDS!");
*   break;
* case 2:
* case 3:
* case 4:
* case 5:
* case 6:
*   System.out.println("Dia Util");
*   break;
}
* ent temos esse outro metodo caso seja possivel!

* */