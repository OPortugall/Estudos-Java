import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        int numeroConta = 0;
        String agencia = "";
        String nomeCliente = "";
        double saldo = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("-".repeat(10) + "Seja Bem-vindo ao seu Banco" + "-".repeat(10));

        System.out.print("Por favor, digite o número da sua conta: ");
        numeroConta = sc.nextInt();
        sc.nextLine();

        System.out.print("Por favor, digite o número da agência: ");
        agencia = sc.nextLine();

        System.out.print("Por favor, digite seu nome: ");
        nomeCliente = sc.nextLine();

        System.out.print("Por favor, digite o saldo inicial: ");
        saldo = sc.nextDouble();
        sc.nextLine();

        System.out.println("#".repeat(10) + "Carregando as informações" + "#".repeat(10));
        Thread.sleep(500);

        String mensagem = """
                Olá %s, obrigado por criar uma conta em nosso banco!
                Agência: %s
                Conta = %d
                Saldo disponível para saque: R$ %.2f
                """.formatted(nomeCliente, agencia, numeroConta, saldo);

        System.out.println(mensagem);

        System.out.println("#".repeat(10) + "Encerrando seu atendimento" + "#".repeat(10));

        sc.close();
    }
}
