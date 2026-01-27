package reis.rafa.aulasjava;

import java.util.Scanner;

public class lacorepeticao {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um numero, eu vou contar até ele! ");
        int conta = 0;
        long num = teclado.nextLong();

        while (conta <= num) {
            System.out.print(conta + ", ");
            conta += 1;
            if (conta == 51) {
                System.out.println();
            }

        }
        //Imprima todos os numeros pares de 0 ate 1000

        for (int i = 0; i <= 1000; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        //imprima dado um numero de 0 a 50, imprima os primeiros 25 numeros e depois parar o laco
        int valorMax = 50;
        for (int i = 0; i <= valorMax; i++) {    //desse jeito ha um excesso de uso de recurso da cpu, precisamos quebrar o laco ate os 25
            if (i <= 25) {
                System.out.println(i);
            }
            System.out.println("Codigo excedendo o Laco " + i); //um "Reagente" para enxegarmos o laco rodando mesmo apos os 25


        }
        //maneira correta
        for (int i = 0; i <= valorMax; i++) {
            if (i > 25) {
                break;
            }
            System.out.println(i);
        }
    }
}