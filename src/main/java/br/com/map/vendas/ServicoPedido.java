package br.com.map.vendas;

public class ServicoPedido {

    private final ServicoDesconto servicoDesconto = new ServicoDesconto();
    private final ServicoPagamento servicoPagamento = new ServicoPagamento();
    private final RepositorioPedido repositorioPedido = new RepositorioPedido();
    private final ServicoNotificacao servicoNotificacao = new ServicoNotificacao();

    public void processarPedido(Pedido pedido, String formaPagamento) {
        double total = pedido.calcularTotal();

        total = servicoDesconto.aplicarDesconto(total);

        System.out.println("Cliente: "
                + pedido.getCliente().getNome());

        System.out.println("Total: " + total);

        servicoPagamento.processarPagamento(formaPagamento);

        repositorioPedido.salvar(pedido);

        servicoNotificacao.enviarConfirmacao(pedido);
    }
}