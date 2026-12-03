import java.util.Scanner;

public class Usuario {
    String nome = "";

    public static void main(String[] args) throws Exception {

        SmartTv smartTv = new SmartTv();

        System.out.println("TV ligada? " + smartTv.ligada);
        System.out.println("Canal Atual: " + smartTv.canal);
        System.out.println("Volume Atual: " + smartTv.volume);

        smartTv.ligar();
        System.out.println("Novo Status: TV ligada? " + smartTv.ligada);

        smartTv.desligar();
        System.out.println("Novo Status: TV ligada? " + smartTv.ligada);

        smartTv.aumentarVolume();
        System.out.println("Novo volume: " + smartTv.volume);

        smartTv.diminuirVolume();
        System.out.println("Novo volume: " + smartTv.volume);

        smartTv.mudarCanal(14);
        System.out.println("Novo Canal: " + smartTv.canal);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome");
        String nome = scanner.nextLine();

        System.out.println("Seu nome é: " + nome);

        scanner.close();
    }
}
