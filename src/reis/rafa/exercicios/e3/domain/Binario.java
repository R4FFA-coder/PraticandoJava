package br.edu.uninter.e2.domain;

public class Binario {

    public void converterParaBinario(int numero){
        String binario = Integer.toBinaryString(numero);
        System.out.println(binario);

    }
}
