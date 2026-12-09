package lanchonete.atendimento.cozinha;

public class Cozinheiro {
    public void adcionarLancheNoBalcao() {
        lavarIngredientes();
        System.out.println("Adicionando lanche no balcão");
    }

    private void lavarIngredientes() {
        System.out.println("Lavando ingredientes");
    }

    /*
     * public void pedirParaTrocarGas(Atendente atendente) {
     * atendente.trocarGas();
     * }
     */

    public void pedirIngredientes(Almoxarife almoxarife) {
        almoxarife.entregarIngredientes();
    }

}
