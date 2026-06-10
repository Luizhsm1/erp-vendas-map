package br.com.map.vendas;

public class PagamentoCartao implements MetodoPagamento {

    @Override
    public void processar() {
        System.out.println("Pagamento CARTÃO");
    }
}