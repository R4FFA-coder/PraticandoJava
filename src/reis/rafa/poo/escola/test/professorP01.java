package reis.rafa.poo.escola.test;
import reis.rafa.poo.escola.dominio.Professor;
public class professorP01 {
    public static void main(String[] args) {
        Professor professor = new Professor();  //Cria a instancia da classe Professor para criar o objeto
        Professor professor02 = new Professor();  //Cria a instancia da classe Professor para criar o objeto

        professor.setIdade(48);
        professor.setNome("José Oliveira");
        professor.setSexo('M');
        professor.setMatricula(111222.000);
        professor02.init("Marcos", 39, 345010.111,'M');

        professor02.imprime();

        System.out.println("");
        System.out.println(professor.getNome());
        System.out.println(professor.getIdade());
        System.out.println(professor.getSexo());
        System.out.println(professor.getMatricula());



    }
}
