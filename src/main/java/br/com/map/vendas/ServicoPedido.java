package br.com.map.vendas;

public class ServicoPedido {

    public void processarPedido(Pedido pedido, String formaPagamento) {

        double total = 0;

        for (ItemPedido item : pedido.getItens()) {
            total += item.getProduto().getPreco()
                    * item.getQuantidade();
        }

        if (total > 500) {
            total -= total * 0.1;
        }

        System.out.println("Cliente: "
                + pedido.getCliente().getNome());

        System.out.println("Total: " + total);

        if (formaPagamento.equals("PIX")) {

            System.out.println("Pagamento PIX");

        } else if (formaPagamento.equals("CARTAO")) {

            System.out.println("Pagamento CARTÃO");

        } else if (formaPagamento.equals("DINHEIRO")) {

            System.out.println("Pagamento DINHEIRO");

        } else {

            throw new RuntimeException(
                    "Forma de pagamento inválida");
        }

        System.out.println("Salvando pedido...");

        System.out.println("Enviando confirmação...");
    }
}