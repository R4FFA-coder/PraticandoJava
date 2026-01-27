package reis.rafa.poo.calculadora;

public class Calculadora {
    public void somaDoisNumeros() {  //metodo void porque nao retorna nenhum valor, apenas mostra a saida.(retorno é diferente de saida)
        System.out.println(10 + 10);
    }

    public void subDoisNumeros() {
        System.out.println(20 - 5);
    }

    public void multiplicaDoisNumeros(int n1, int n2) { //com parametros
        System.out.println(n1 * n2);
    }

    public double divideDoisNumeros(double n1, double n2) {
        if (n2 != 0) {
            return n1 / n2;
        }
        return 0;
    }

    public void alteraDoisNumeros(int num1, int num2) {
        num1 = 30;

        System.out.println("num1 " + num1);
        System.out.println("num2 " + num2);
    }

    public void somaArray(int[] numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println(soma);
    }

    public void somaVarArgs(int... numeros) { //converte entrada int em array
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println(soma);
    }}