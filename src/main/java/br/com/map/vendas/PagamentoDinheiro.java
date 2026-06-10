package br.com.map.vendas;

public class PagamentoDinheiro implements MetodoPagamento {

    @Override
    public void processar() {
        System.out.println("Pagamento DINHEIRO");
    }
}