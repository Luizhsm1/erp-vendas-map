package br.com.map.vendas;

public class ServicoPagamento {

    public void processarPagamento(String formaPagamento) {
        if (formaPagamento.equals("PIX")) {
            System.out.println("Pagamento PIX");
        } else if (formaPagamento.equals("CARTAO")) {
            System.out.println("Pagamento CARTÃO");
        } else if (formaPagamento.equals("DINHEIRO")) {
            System.out.println("Pagamento DINHEIRO");
        } else {
            throw new RuntimeException("Forma de pagamento inválida");
        }
    }
}