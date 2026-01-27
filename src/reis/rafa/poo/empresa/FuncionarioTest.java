package reis.rafa.poo.empresa;

public class FuncionarioTest {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.init("Roberto", 35, 1200, 1000, 2200, "Controlador de Acesso");

        funcionario.imprimeDado();
        funcionario.mediaSalarios();

    }
}