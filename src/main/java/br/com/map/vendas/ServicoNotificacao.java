package br.com.map.vendas;

public class ServicoNotificacao {

    public void enviarConfirmacao(Pedido pedido) {
        System.out.println("Enviando confirmação para "
                + pedido.getCliente().getNome());
    }
}