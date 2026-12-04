public class Binario {
    /**
     * Programa que traduz um numero Interio para Binario
     *
     * @param numero
     */

    public void converterParaBinario(int numero) {
        String binario = Integer.toBinaryString(numero);
        System.out.println(numero + " Em Binario é: " + binario);

    }
}
