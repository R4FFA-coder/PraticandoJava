package reis.rafa.exercicio.e1;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public Funcionario() {
    }

    public void imprimeNovo() {
        System.out.println("INFORMACOES DO FUNCIONARIO");
        double salarioNovo;
        if (salario <= 150) {
            salarioNovo = salario + salario * (double) 25 / 100;
            System.out.println("NOME: " + nome + "/ SALARIO ANTIGO:R$ " + salario + "/ SALARIO COM REAJUSTO:R$ " + salarioNovo);
            return;
        }
        if (salario <= 300) {
            salarioNovo = salario + salario * (double) 20 / 100;
            System.out.println("NOME: " + nome + "/ SALARIO ANTIGO:R$ " + salario + "/ SALARIO COM REAJUSTO:R$ " + salarioNovo);
            return;
        }
        if (salario <= 600) {
            salarioNovo = salario + salario * (double) 15 / 100;
            System.out.println("NOME: " + nome + "/ SALARIO ANTIGO:R$ " + salario + "/ SALARIO COM REAJUSTO:R$ " + salarioNovo);
            return;
        } else {
            salarioNovo = salario + salario * (double) 10 / 100;
            System.out.println("NOME: " + nome + "/ SALARIO ANTIGO:R$ " + salario + "/ SALARIO COM REAJUSTO:R$ " + salarioNovo);
            return;
        }
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}