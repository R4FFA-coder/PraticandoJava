package br.edu.uninter.e1;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Imprimir {
    private int a;
    private int b;

    public void menu(){
        Scanner teclado = new Scanner(System.in); // Criei um objeto que escutara o teclado
        System.out.println("Olá, sou o listador que mostrara todos os numeros impares entre um numero 'A' e 'B'");
        System.out.println("Primeiro, Digite o primeiro numero da sequencia: (A)");
        try {
            a = teclado.nextInt();
        }
        catch (InputMismatchException e){
            System.out.println("Erro: "+e);
            System.out.println("Reinicie o programa e Digite um numero valido sem letra e sem ponto ou virgula");
        }

        System.out.println("Agora digite o numero final: (B)");
        try {
            b = teclado.nextInt();
        }
        catch (InputMismatchException e){
            System.out.println("Erro: "+e);
            System.out.println("Digite um numero valido");
        }

        imprimeImpares(a,b);
    }

    private void imprimeImpares(int a, int b){
        ArrayList<Integer> lista= new ArrayList<>();

        while(a < b){

            if(a % 2 != 0){
            lista.add(a);
            }
            a += 1;
        }
        for (int i : lista) {
            System.out.println(i);
        }
    }
}