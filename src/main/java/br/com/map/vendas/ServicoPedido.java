package br.com.map.vendas;

public class ServicoPedido {

    private final ServicoDesconto servicoDesconto;
    private final ServicoPagamento servicoPagamento;
    private final RepositorioPedido repositorioPedido;
    private final ServicoNotificacao servicoNotificacao;

    public ServicoPedido(
            ServicoDesconto servicoDesconto,
            ServicoPagamento servicoPagamento,
            RepositorioPedido repositorioPedido,
            ServicoNotificacao servicoNotificacao) {

        this.servicoDesconto = servicoDesconto;
        this.servicoPagamento = servicoPagamento;
        this.repositorioPedido = repositorioPedido;
        this.servicoNotificacao = servicoNotificacao;
    }

    public void processarPedido(Pedido pedido, MetodoPagamento metodoPagamento) {
        double total = pedido.calcularTotal();

        total = servicoDesconto.aplicarDesconto(total);

        System.out.println("Cliente: "
                + pedido.getCliente().getNome());

        System.out.println("Total: " + total);

        servicoPagamento.processarPagamento(metodoPagamento);

        repositorioPedido.salvar(pedido);

        servicoNotificacao.enviarConfirmacao(pedido);
    }
}