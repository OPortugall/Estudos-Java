public class MinhaClasse {

    public static void main(String[] args) {
        System.out.print("Olá mundo!");

        String primeiroNome = "Leonardo";
        String segundoNome = "Portugal";

        String nomeCompleto = nomeCompleto(primeiroNome, segundoNome);

        System.out.print(nomeCompleto);
    }

    public static String nomeCompleto(String primeiroNome, String segundoNome) {
        return primeiroNome.concat(" ").concat(segundoNome);
    }

}