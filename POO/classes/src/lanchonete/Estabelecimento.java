package lanchonete;

import lanchonete.area.cliente.Cliente;
import lanchonete.atendimento.Atendente;
import lanchonete.atendimento.cozinha.Almoxarife;
import lanchonete.atendimento.cozinha.Cozinheiro;

public class Estabelecimento {
    public static void main(String[] args) {
        Cozinheiro cozinheiro = new Cozinheiro();
        cozinheiro.adcionarLancheNoBalcao();
        // cozinheiro.lavarIngredientes();

        Almoxarife almoxarife = new Almoxarife();
        // almoxarife.controlarEntrada();
        // almoxarife.entregarIngredientes();

        Atendente atendente = new Atendente();
        atendente.servindoMesa();
        // atendente.trocarGas();

        Cliente cliente = new Cliente();
        cliente.fazerPedido();
        // cliente.consultarSaldo();

        cozinheiro.pedirIngredientes(almoxarife);
        // cozinheiro.pedirParaTrocarGas(atendente);
    }
}
