package lanchonete.area.cliente;

public class Cliente {
    public void fazerPedido() {
        System.out.println("Fazendo o pedido");
    }

    public void pagarConta() {
        System.out.println("Pagando a conta");
        consultarSaldo();
    }

    private void consultarSaldo() {
        System.out.println("Consultando o saldo");
    }
}
