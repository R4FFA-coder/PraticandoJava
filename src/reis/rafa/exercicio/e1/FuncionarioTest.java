package reis.rafa.exercicio.e1;

public class FuncionarioTest {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario("Raimundo", 600);
        Funcionario funcionario2 = new Funcionario("Vanessa", 2200);
        Funcionario[] funcionarios ={funcionario, funcionario2};

        funcionario.imprimeNovo();
        System.out.println("");
        funcionario2.imprimeNovo();
        System.out.println("");



    }
}
