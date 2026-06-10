package br.com.map.vendas;

public class NotificacaoEmail implements ServicoNotificacao {

    @Override
    public void enviarConfirmacao(Pedido pedido) {
        System.out.println("Enviando confirmação para "
                + pedido.getCliente().getNome());
    }
}