// CONCLUIDO Escreva um programa que leia um número inteiro e mostre a sua conversão em binário.


import java.awt.*;
import java.util.Scanner;

public class BinarioTest {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Binario numero = new Binario();
        System.out.println("Ola, esse Programa convertera qualquer numero Inteiro que voce digitar em Binario");
        int a = teclado.nextInt();
        numero.converterParaBinario(a);

    }

}
