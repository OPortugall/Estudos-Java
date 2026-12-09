package lanchonete.atendimento.cozinha;

public class Almoxarife {
    void controlarEntrada() {
        System.out.println("Controlando entrada do pessoal");
    }

    public void controlarSaida() {
        System.out.println("Controlando saida do pessoal");
    }

    void entregarIngredientes() {
        System.out.println("Entregando ingredientes");
        controlarSaida();
    }
}
