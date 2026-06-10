package br.com.map.vendas;

public class PagamentoPix implements MetodoPagamento {

    @Override
    public void processar() {
        System.out.println("Pagamento PIX");
    }
}