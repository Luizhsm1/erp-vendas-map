package br.com.map.vendas;

import java.util.List;

public class Aplicacao {

    public static void main(String[] args) {

        Produto notebook =
                new Produto("Notebook", 3000);

        Produto mouse =
                new Produto("Mouse", 100);

        ItemPedido item1 =
                new ItemPedido(notebook, 1);

        ItemPedido item2 =
                new ItemPedido(mouse, 2);

        Cliente cliente =
                new Cliente("Luiz");

        Pedido pedido = new Pedido(cliente, List.of(item1, item2));

       ServicoPedido servico = 
                new ServicoPedido(
                new ServicoDesconto(),
                new ServicoPagamento(),
                new RepositorioPedidoMemoria(),
                new NotificacaoEmail()
        );

        servico.processarPedido(pedido, new PagamentoPix());
    }
}