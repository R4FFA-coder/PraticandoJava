import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Funcionario {
    /**
     * Escreve um programa que leia o nome e salário atual de um funcionário. O programa calculará
     * seu novo salário (segundo condições) e mostrara o nome, o salário atual e o salário reajustado do
     * funcionário:
     * repete o processo até que seja digitado FIM no lugar do nome do funcionário;
     *  mostra ao final do programa a soma dos salários atuais, a soma dos salários reajustados e a
     * diferença entre eles
     */

    private String nome;
    private double salario;
    private ArrayList<Double> salarioAntigo = new ArrayList<>();
    private ArrayList<Double> salarioReajustado = new ArrayList<>();

    public Funcionario() {
    }

    public void menu() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Olá. Sou o programa que calculará o novo salario reajustado");
        System.out.println("Informe o nome do funcionario e o valor do salario atual");
        System.out.println("(CASO DESEJE SAIR ESCREVA 'FIM' NO NOME DO FUNCIONARIO!)");

        while (true) {
            try {
                System.out.println("Digite o NOME do funcionario:");
                nome = teclado.nextLine().trim();
                if (nome.isEmpty()) {
                    System.out.println("Campo Vazio. Digite um nome para prosseguir");
                    continue;
                }
                if (nome.equalsIgnoreCase("FIM")) {
                    System.out.println("Finalizando Programa...");
                    System.out.println("----Mostrando as Somas e diferencas entre salario e salario com reajuste ------");
                    resultado();

                    return;
                }
            } catch (InputMismatchException e) {
                System.out.println("Nome incompativel, certifique de nao usar Numeros! tente novamente");
                continue;
            }
            try {
                System.out.println("Digite o SALARIO atual do funcionario ex: (1000.00)");
                salario = teclado.nextDouble();
                teclado.nextLine(); // consumir a quebra de linha para evitar encerramento
            } catch (InputMismatchException e) {
                System.out.println("Valor digitado incorreto. certifique de digitar corretamente apenas numeros");
                return;
            }
            System.out.println("Calculando reajuste de: " + nome);
            salarioReajustado.addLast(reajustaSalario(nome, salario));
            salarioAntigo.addLast(salario);
            System.out.println("FUNCIONARIO: " + nome + " Salario ATUAL: RS" + String.format("%.2f", salario) + " SALARIO REAJUSTADO: " + "RS" + String.format("%.2f", salarioReajustado.getLast()));
        }


    }

    private double reajustaSalario(String nome, double salario) {
        double salarioReajustado;
        if (salario <= 150) {
            return salarioReajustado = salario + salario * 25 / 100;
        } else if (salario <= 300) {
            return salario + salario * 20 / 100;
        } else if (salario <= 600) {
            return salarioReajustado = salario + salario * 15 / 100;
        } else {
            return salarioReajustado = salario + salario * 10 / 100;
        }

    }

    private double somaSalarioAntigo() {
        double salarioA = 0;
        for (double i : this.salarioAntigo) {
            salarioA += i;
        }

        return salarioA;
    }

    private double somaSalarioReajustado() {
        double salarioB = 0;
        for (double i : salarioReajustado) {
            salarioB += i;
        }

        return salarioB;
    }

    private double diferencaSalarios() {
        double resultadoDiferenca;
        return resultadoDiferenca = somaSalarioReajustado() - somaSalarioAntigo();
    }

    private void resultado() {
        System.out.println("SOMA DOS SALARIOS ANTIGOS: RS" + String.format("%.2f", somaSalarioAntigo()));
        System.out.println("SOMA DOS SALARIOS COM REAJUSTE: RS" + String.format("%.2f", somaSalarioReajustado()));
        System.out.println("DIFERENCA ENTRE SALARIOS ATUAIS E SALARIOS REAJUSTADOS: RS" + String.format("%.2f", diferencaSalarios()));

    }
}