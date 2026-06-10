package br.com.map.vendas;

public class ServicoPagamento {

    public void processarPagamento(MetodoPagamento metodoPagamento) {
        metodoPagamento.processar();
    }
}