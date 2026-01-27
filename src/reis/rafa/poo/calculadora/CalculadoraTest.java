package reis.rafa.poo.calculadora;

public class CalculadoraTest {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        int num1 = 20; //esse num1 nao é referencia do num1 do metodo, pois tipo primitivo envia um copia do objeto n referencia. 20 vai pro metodo, mas o metodo "retorna" um novo objeto com outro valor.
        int num2 = 25;
        int[] numeros = {1,2,3,4,5,6};

        calculadora.somaDoisNumeros();
        calculadora.subDoisNumeros();
        calculadora.multiplicaDoisNumeros(50, 2);

        System.out.println(calculadora.divideDoisNumeros(20,2));
        System.out.println("Finaliando Calculadora...");
        System.out.println("");
        calculadora.alteraDoisNumeros(num1, num2);
        calculadora.alteraDoisNumeros(10, 12);
        System.out.println("");
        calculadora.somaArray(numeros); //n aceita int como parametro
        calculadora.somaVarArgs(1,2,3,45,5); //transforma int em array
}}