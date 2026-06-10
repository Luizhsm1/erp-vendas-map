package br.com.map.vendas;

public class RepositorioPedidoMemoria implements RepositorioPedido {

    @Override
    public void salvar(Pedido pedido) {
        System.out.println("Salvando pedido...");
    }
}