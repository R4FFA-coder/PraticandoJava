package reis.rafa.exercicio.e1;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        //A e B, imprime todos os impares entre A e B.

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite Dois numero e eu irei imprimir os numeros impares entre os dois numeros! ");

        int A = teclado.nextInt();
        System.out.println("Agora digite o Segundo numero");
        int B = teclado.nextInt();

        for (int i = A; i <= B; i++) {
            if (i % 2 != 0) {
                System.out.println(i);

            }


        }
    }
}