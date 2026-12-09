import java.util.Scanner;

public class Contador {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro parametro: ");
        int primeiroParametro = sc.nextInt();

        System.out.println("Digite o segundo parametro: ");
        int segundoParametro = sc.nextInt();

        try {
            contar(primeiroParametro, segundoParametro);
        } catch (ParametrosInvalidosException exception) {
            System.out.println(exception.getMessage());
        }

        sc.close();
    }

    static void contar(int primeiroParametro, int segundoParametro) throws ParametrosInvalidosException {
        if (primeiroParametro > segundoParametro) {
            throw new ParametrosInvalidosException("O segundo parametro deve ser maior que o primeiro parametro");
        }

        int contar = segundoParametro - primeiroParametro;
        for (int i = 1; i <= contar; i++) {
            System.out.println("Imprimindo o número: " + i);
        }
    }

}
