import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        String alunos[] = { "FELIPE", "JONAS", "JULIA", "MARCOS" };

        for (String aluno : alunos) {
            System.out.println("nome do aluno é: " + aluno);
        }

        System.out.println("Discando...");

        do {
            System.out.println("Telefone tocando");

        } while (tocando());

        System.out.println("Alô !!!");
    }

    private static boolean tocando() {
        boolean atendeu = new Random().nextInt(3) == 1;
        System.out.println("Atendeu? " + atendeu);

        return !atendeu;
    }
}
